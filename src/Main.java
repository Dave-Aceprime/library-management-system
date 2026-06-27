import data.BookCatalogSeeder;
import data.FileManager;
import exceptions.BookNotAvailableException;
import exceptions.UserNotAuthorizedException;
import model.Admin;
import model.Book;
import model.Fine;
import model.Librarian;
import model.Student;
import model.User;
import service.LibraryService;
import service.UserService;
import util.ConsoleUI;
import util.InputValidator;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

/**
 * Entry point and menu loop for the Library Management System.
 *
 * Main is deliberately "thin": it only wires together LibraryService,
 * UserService, FileManager, and ConsoleUI, and drives the menu loop.
 * It contains no business rules of its own — those all live in the
 * service layer, where they can be reused or tested independently of
 * this console interface.
 */
public class Main {

    private static final String BOOKS_FILE = "data/books.txt";
    private static final String USERS_FILE = "data/users.txt";

    private static final LibraryService libraryService = new LibraryService();
    private static final UserService userService = new UserService();
    private static final FileManager fileManager = new FileManager(BOOKS_FILE, USERS_FILE);

    private static final Scanner scanner = new Scanner(System.in);
    private static final InputValidator input = new InputValidator(scanner);

    public static void main(String[] args) {
        // Uncomment the line below ONLY if running in plain Windows cmd.exe
        // and colors render as garbled escape codes instead of actual color.
        // VS Code's integrated terminal does NOT need this.
        // ConsoleUI.enableAnsiOnWindows();

        bootstrapData();

        ConsoleUI.printHeader("Library Management System");
        ConsoleUI.printInfo("Welcome! Please log in to continue.");

        runMainLoop();

        ConsoleUI.printInfo("Goodbye!");
        scanner.close();
    }

    // ---------------------------------------------------------------
    // STARTUP: load saved data, or seed fresh demo data on first run
    // ---------------------------------------------------------------

    private static void bootstrapData() {
        try {
            List<User> loadedUsers = fileManager.loadUsers();
            List<Book> loadedBooks = fileManager.loadBooks();

            if (loadedUsers.isEmpty()) {
                seedDefaultUsers();
            } else {
                for (User user : loadedUsers) {
                    reRegisterLoadedUser(user);
                }
            }

            if (loadedBooks.isEmpty()) {
                seedDefaultBooks();
            } else {
                User systemAdmin = userService.getUserById("A001");
                for (Book book : loadedBooks) {
                    try {
                        libraryService.addBook(book, systemAdmin);
                    } catch (UserNotAuthorizedException e) {
                        // Can't happen: systemAdmin always has Admin-level permission.
                    }
                }
            }
        } catch (IOException e) {
            ConsoleUI.printError("Could not load saved data (" + e.getMessage() + "). Starting fresh.");
            seedDefaultUsers();
            seedDefaultBooks();
        }
    }

    /**
     * Re-inserts a User object that was just loaded from disk back
     * into UserService's internal map. We use registerExistingUser()
     * here rather than the normal registerStudent/Librarian/Admin
     * methods, since those enforce permission checks that make sense
     * for NEW registrations during a session but not for restoring
     * accounts that were already valid in a previous session.
     */
    private static void reRegisterLoadedUser(User user) {
        userService.registerExistingUser(user);
    }

    private static void seedDefaultUsers() {
        // Default demo accounts — change these passwords before any
        // real deployment. Printed once at startup so a first-time
        // user knows how to log in.

        // The very first Admin can't be created through registerAdmin()
        // (it requires an existing Admin as the requester, which is
        // correct for everyday use but impossible on a brand-new
        // system). registerExistingUser() exists in UserService for
        // exactly this one-time bootstrap case.
        userService.registerExistingUser(new Admin("A001", "Library Administrator", "admin123"));
        User admin = userService.getUserById("A001");

        userService.registerStudent("S001", "Kwame Boateng", "student123");
        userService.registerStudent("S002", "Ama Owusu", "student123");

        try {
            userService.registerLibrarian("L001", "Mr. Asante", "librarian123", admin);
        } catch (UserNotAuthorizedException e) {
            // Can't happen: admin was just created with Admin permission level.
        }

        ConsoleUI.printInfo("Demo accounts created:");
        ConsoleUI.printInfo("  Admin     -> ID: A001  Password: admin123");
        ConsoleUI.printInfo("  Librarian -> ID: L001  Password: librarian123");
        ConsoleUI.printInfo("  Student   -> ID: S001  Password: student123");
        ConsoleUI.printInfo("  Student   -> ID: S002  Password: student123");
    }

    private static void seedDefaultBooks() {
        User admin = userService.getUserById("A001");
        for (Book book : BookCatalogSeeder.getSeedBooks()) {
            try {
                libraryService.addBook(book, admin);
            } catch (UserNotAuthorizedException e) {
                ConsoleUI.printError("Could not seed catalog: " + e.getMessage());
                break;
            }
        }
        ConsoleUI.printInfo("Catalog seeded with " + libraryService.getAllBooks().size() + " books.");
    }

    // ---------------------------------------------------------------
    // MAIN LOOP
    // ---------------------------------------------------------------

    private static void runMainLoop() {
        boolean running = true;
        while (running) {
            ConsoleUI.printHeader("Main Menu");
            ConsoleUI.printMenu(new String[] { "Login", "Exit" });
            int choice = input.readIntInRange("Choose an option:", 1, 2);

            if (choice == 2) {
                running = false;
                continue;
            }

            User loggedInUser = handleLogin();
            if (loggedInUser != null) {
                routeToRoleMenu(loggedInUser);
                persistData();
            }
        }
    }

    private static User handleLogin() {
        String userId = input.readNonEmptyString("User ID:");
        String password = input.readNonEmptyString("Password:");
        User user = userService.login(userId, password);
        if (user == null) {
            ConsoleUI.printError("Invalid credentials.");
            return null;
        }
        ConsoleUI.printSuccess("Welcome, " + user.getName() + " (" + user.getRole() + ")");
        return user;
    }

    private static void routeToRoleMenu(User user) {
        if (user instanceof Student) {
            studentMenu((Student) user);
        } else if (user instanceof Librarian) {
            librarianMenu(user);
        } else if (user instanceof Admin) {
            adminMenu(user);
        }
    }

    // ---------------------------------------------------------------
    // STUDENT MENU
    // ---------------------------------------------------------------

    private static void studentMenu(Student student) {
        boolean loggedIn = true;
        while (loggedIn) {
            ConsoleUI.printHeader("Student Menu");
            ConsoleUI.printMenu(new String[] {
                    "Search Books", "Browse by Genre", "Borrow Book",
                    "Return Book", "View My Borrowed Books", "View My Fines",
                    "Pay a Fine", "Logout"
            });
            int choice = input.readIntInRange("Choose an option:", 1, 8);

            switch (choice) {
                case 1: searchBooks(); break;
                case 2: browseByGenre(); break;
                case 3: borrowBookFlow(student); break;
                case 4: returnBookFlow(student); break;
                case 5: viewBorrowedBooks(student); break;
                case 6: viewFines(student); break;
                case 7: payFineFlow(student); break;
                case 8: loggedIn = false; break;
            }
        }
    }

    private static void borrowBookFlow(Student student) {
        String isbn = input.readNonEmptyString("Enter ISBN of the book to borrow:");
        try {
            libraryService.borrowBook(isbn, student, true);
            ConsoleUI.printSuccess("Book borrowed successfully! Due in "
                    + Student.LOAN_PERIOD_DAYS + " days.");
        } catch (BookNotAvailableException | UserNotAuthorizedException e) {
            ConsoleUI.printError(e.getMessage());
        }
    }

    private static void returnBookFlow(Student student) {
        String isbn = input.readNonEmptyString("Enter ISBN of the book to return:");
        if (!student.hasBorrowed(isbn)) {
            ConsoleUI.printWarning("You don't currently have this book borrowed.");
            return;
        }
        Fine fine = libraryService.returnBook(isbn, student);
        if (fine.isOverdue()) {
            ConsoleUI.printWarning(String.format(
                    "Book returned LATE. Fine issued: GHS %.2f", fine.getAmount()));
        } else {
            ConsoleUI.printSuccess("Book returned on time. No fine.");
        }
    }

    private static void viewBorrowedBooks(Student student) {
        ConsoleUI.printHeader("My Borrowed Books");
        if (student.getBorrowedBooks().isEmpty()) {
            ConsoleUI.printWarning("You have no books currently borrowed.");
            return;
        }
        for (var entry : student.getBorrowedBooks().entrySet()) {
            Book book = libraryService.getBookByIsbn(entry.getKey());
            String title = (book != null) ? book.getTitle() : "(unknown book)";
            ConsoleUI.printInfo("\"" + title + "\" - due " + entry.getValue());
        }
    }

    private static void viewFines(Student student) {
        ConsoleUI.printHeader("My Fines");
        List<Fine> fines = student.getFines();
        ConsoleUI.printTable(fines, Fine::toString);
        ConsoleUI.printInfo(String.format("Total unpaid: GHS %.2f", student.getTotalUnpaidFines()));
    }

    private static void payFineFlow(Student student) {
        if (student.getFines().isEmpty()) {
            ConsoleUI.printWarning("You have no fines on record.");
            return;
        }
        String isbn = input.readNonEmptyString("Enter ISBN of the fine to pay:");
        boolean paid = libraryService.payFine(student, isbn);
        if (paid) {
            ConsoleUI.printSuccess("Fine paid successfully.");
        } else {
            ConsoleUI.printError("No unpaid fine found for that ISBN.");
        }
    }

    // ---------------------------------------------------------------
    // SHARED: SEARCH / BROWSE (available to any logged-in role)
    // ---------------------------------------------------------------

    private static void searchBooks() {
        String query = input.readNonEmptyString("Search by title, author, genre, or ISBN:");
        List<Book> results = libraryService.search(query);
        ConsoleUI.printHeader("Search Results");
        ConsoleUI.printTable(results, Book::toString);
    }

    private static void browseByGenre() {
        ConsoleUI.printHeader("Available Genres");
        List<String> genres = BookCatalogSeeder.getGenres();
        for (int i = 0; i < genres.size(); i++) {
            ConsoleUI.printInfo((i + 1) + ". " + genres.get(i));
        }
        int choice = input.readIntInRange("Choose a genre number:", 1, genres.size());
        String selectedGenre = genres.get(choice - 1);
        List<Book> results = libraryService.getBooksByGenre(selectedGenre);
        ConsoleUI.printHeader(selectedGenre);
        ConsoleUI.printTable(results, Book::toString);
    }

    // ---------------------------------------------------------------
    // LIBRARIAN MENU
    // ---------------------------------------------------------------

    private static void librarianMenu(User librarian) {
        boolean loggedIn = true;
        while (loggedIn) {
            ConsoleUI.printHeader("Librarian Menu");
            ConsoleUI.printMenu(new String[] {
                    "Search Books", "Browse by Genre", "View All Books",
                    "Add Book", "Remove Book", "Logout"
            });
            int choice = input.readIntInRange("Choose an option:", 1, 6);

            switch (choice) {
                case 1: searchBooks(); break;
                case 2: browseByGenre(); break;
                case 3: viewAllBooks(); break;
                case 4: addBookFlow(librarian); break;
                case 5: removeBookFlow(librarian); break;
                case 6: loggedIn = false; break;
            }
        }
    }

    private static void viewAllBooks() {
        ConsoleUI.printHeader("Full Catalog");
        ConsoleUI.printTable(libraryService.getAllBooks(), Book::toString);
    }

    private static void addBookFlow(User requester) {
        String isbn = input.readNonEmptyString("ISBN:");
        if (!input.isValidIsbn(isbn)) {
            ConsoleUI.printError("That ISBN looks too short to be valid.");
            return;
        }
        String title = input.readNonEmptyString("Title:");
        String author = input.readNonEmptyString("Author:");

        List<String> genres = BookCatalogSeeder.getGenres();
        ConsoleUI.printInfo("Choose a genre:");
        for (int i = 0; i < genres.size(); i++) {
            ConsoleUI.printInfo((i + 1) + ". " + genres.get(i));
        }
        int genreChoice = input.readIntInRange("Genre number:", 1, genres.size());
        String genre = genres.get(genreChoice - 1);

        Book book = new Book(isbn, title, author, genre);
        try {
            libraryService.addBook(book, requester);
            ConsoleUI.printSuccess("Book added to catalog.");
        } catch (UserNotAuthorizedException e) {
            ConsoleUI.printError(e.getMessage());
        }
    }

    private static void removeBookFlow(User requester) {
        String isbn = input.readNonEmptyString("ISBN of book to remove:");
        try {
            libraryService.removeBook(isbn, requester);
            ConsoleUI.printSuccess("Book removed from catalog (if it existed).");
        } catch (UserNotAuthorizedException e) {
            ConsoleUI.printError(e.getMessage());
        }
    }

    // ---------------------------------------------------------------
    // ADMIN MENU
    // ---------------------------------------------------------------

    private static void adminMenu(User admin) {
        boolean loggedIn = true;
        while (loggedIn) {
            ConsoleUI.printHeader("Admin Menu");
            ConsoleUI.printMenu(new String[] {
                    "Search Books", "Browse by Genre", "View All Books",
                    "Add Book", "Remove Book", "Register Student",
                    "Register Librarian", "Register Admin", "Remove User",
                    "View All Users", "Logout"
            });
            int choice = input.readIntInRange("Choose an option:", 1, 11);

            switch (choice) {
                case 1: searchBooks(); break;
                case 2: browseByGenre(); break;
                case 3: viewAllBooks(); break;
                case 4: addBookFlow(admin); break;
                case 5: removeBookFlow(admin); break;
                case 6: registerStudentFlow(); break;
                case 7: registerLibrarianFlow(admin); break;
                case 8: registerAdminFlow(admin); break;
                case 9: removeUserFlow(admin); break;
                case 10: viewAllUsers(); break;
                case 11: loggedIn = false; break;
            }
        }
    }

    private static void registerStudentFlow() {
        String userId = input.readNonEmptyString("New Student ID:");
        String name = input.readNonEmptyString("Name:");
        String password = input.readNonEmptyString("Password:");
        userService.registerStudent(userId, name, password);
        ConsoleUI.printSuccess("Student registered.");
    }

    private static void registerLibrarianFlow(User admin) {
        String userId = input.readNonEmptyString("New Librarian ID:");
        String name = input.readNonEmptyString("Name:");
        String password = input.readNonEmptyString("Password:");
        try {
            userService.registerLibrarian(userId, name, password, admin);
            ConsoleUI.printSuccess("Librarian registered.");
        } catch (UserNotAuthorizedException e) {
            ConsoleUI.printError(e.getMessage());
        }
    }

    private static void registerAdminFlow(User admin) {
        String userId = input.readNonEmptyString("New Admin ID:");
        String name = input.readNonEmptyString("Name:");
        String password = input.readNonEmptyString("Password:");
        try {
            userService.registerAdmin(userId, name, password, admin);
            ConsoleUI.printSuccess("Admin registered.");
        } catch (UserNotAuthorizedException e) {
            ConsoleUI.printError(e.getMessage());
        }
    }

    private static void removeUserFlow(User admin) {
        String userId = input.readNonEmptyString("User ID to remove:");
        try {
            userService.removeUser(userId, admin);
            ConsoleUI.printSuccess("User removed (if they existed).");
        } catch (UserNotAuthorizedException e) {
            ConsoleUI.printError(e.getMessage());
        }
    }

    private static void viewAllUsers() {
        ConsoleUI.printHeader("All Users");
        ConsoleUI.printTable(userService.getAllUsers(), User::toString);
    }

    // ---------------------------------------------------------------
    // PERSISTENCE
    // ---------------------------------------------------------------

    private static void persistData() {
        try {
            fileManager.saveBooks(libraryService.getAllBooks());
            fileManager.saveUsers(userService.getAllUsers());
        } catch (IOException e) {
            ConsoleUI.printError("Could not save data: " + e.getMessage());
        }
    }
}
