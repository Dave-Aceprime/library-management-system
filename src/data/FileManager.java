package data;

import model.Admin;
import model.Book;
import model.Librarian;
import model.Student;
import model.User;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Handles all reading/writing of Book and User data to plain text files.
 * Uses a simple "|"-delimited format — easy to inspect, easy to explain,
 * and avoids pulling in a JSON library just for this scope of project.
 *
 * File formats:
 *   books.txt  -> isbn|title|author|genre|available
 *   users.txt  -> role|userId|name|password
 *
 * NOTE on scope: a Student's currently-borrowed books and fine history
 * are NOT persisted by this class. Modeling that relationally (which
 * student borrowed which book, with which due date, generating which
 * fines) properly belongs in a real database with foreign keys, not a
 * flat text file. For this project, borrowed/fine state lives only in
 * memory for the duration of a single run — call this out explicitly
 * in your README as a deliberate scope boundary, not an oversight.
 *
 * This class deliberately contains NO business rules (no permission
 * checks, no borrow logic) — it only converts objects to/from lines
 * of text. That keeps persistence fully separate from business logic.
 */
public class FileManager {

    private final String booksFilePath;
    private final String usersFilePath;

    public FileManager(String booksFilePath, String usersFilePath) {
        this.booksFilePath = booksFilePath;
        this.usersFilePath = usersFilePath;
    }

    // ---------- BOOKS ----------

    public void saveBooks(List<Book> books) throws IOException {
        try (FileWriter writer = new FileWriter(booksFilePath)) {
            for (Book book : books) {
                writer.write(formatBook(book));
                writer.write(System.lineSeparator());
            }
        }
    }

    public List<Book> loadBooks() throws IOException {
        List<Book> books = new ArrayList<>();
        File file = new File(booksFilePath);
        if (!file.exists()) {
            return books; // no file yet = empty catalog, not an error
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                Book book = parseBook(line);
                if (book != null) {
                    books.add(book);
                }
            }
        }
        return books;
    }

    private String formatBook(Book book) {
        return String.join("|",
                book.getIsbn(),
                book.getTitle(),
                book.getAuthor(),
                book.getGenre(),
                String.valueOf(book.isAvailable()));
    }

    private Book parseBook(String line) {
        String[] parts = line.split("\\|");
        if (parts.length < 5) {
            return null; // malformed line, skip it rather than crash
        }
        Book book = new Book(parts[0], parts[1], parts[2], parts[3]);
        boolean available = Boolean.parseBoolean(parts[4]);
        if (!available) {
            // Book constructor defaults to available=true, so only
            // flip it if the saved state says it was borrowed.
            try {
                book.borrow();
            } catch (Exception ignored) {
                // Can't happen here since we just created the book,
                // but Borrowable.borrow() is a checked exception.
            }
        }
        return book;
    }

    // ---------- USERS ----------

    public void saveUsers(List<User> users) throws IOException {
        try (FileWriter writer = new FileWriter(usersFilePath)) {
            for (User user : users) {
                writer.write(formatUser(user));
                writer.write(System.lineSeparator());
            }
        }
    }

    public List<User> loadUsers() throws IOException {
        List<User> users = new ArrayList<>();
        File file = new File(usersFilePath);
        if (!file.exists()) {
            return users;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                User user = parseUser(line);
                if (user != null) {
                    users.add(user);
                }
            }
        }
        return users;
    }

    private String formatUser(User user) {
        // NOTE on security: this writes the password in PLAIN TEXT,
        // which is fine for this academic project's scope but should
        // be called out explicitly in your README/demo. A production
        // system would store a hash (e.g. BCrypt) instead, and User
        // would never expose getPassword() at all.
        return String.join("|",
                user.getRole(),
                user.getUserId(),
                user.getName(),
                user.getPassword());
    }

    private User parseUser(String line) {
        String[] parts = line.split("\\|");
        if (parts.length < 4) {
            return null;
        }
        String role = parts[0];
        String userId = parts[1];
        String name = parts[2];
        String password = parts[3];

        switch (role) {
            case "Student":
                return new Student(userId, name, password);
            case "Librarian":
                return new Librarian(userId, name, password);
            case "Admin":
                return new Admin(userId, name, password);
            default:
                return null; // unknown role in file, skip
        }
    }
}
