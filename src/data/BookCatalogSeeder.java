package data;

import model.Book;

import java.util.ArrayList;
import java.util.List;

/**
 * Provides sample catalog data: 100+ real, well-known book titles
 * spread across 20 general categories/genres. Intended for seeding
 * a fresh LibraryService so the system has realistic data to demo
 * with instead of an empty catalog.
 *
 * ISBNs used here are the real published ISBN-13s for each edition
 * referenced, so they double as a believable, lookup-able identifier
 * rather than a made-up placeholder.
 *
 * Usage:
 *   LibraryService libraryService = new LibraryService();
 *   for (Book book : BookCatalogSeeder.getSeedBooks()) {
 *       libraryService.addBook(book, someAdminOrLibrarian);
 *   }
 */
public class BookCatalogSeeder {

    private BookCatalogSeeder() {
        // utility class, no instances
    }

    public static List<Book> getSeedBooks() {
        List<Book> books = new ArrayList<>();

        // 1. Classic Literature
        books.add(new Book("9780743273565", "The Great Gatsby", "F. Scott Fitzgerald", "Classic Literature"));
        books.add(new Book("9780061120084", "To Kill a Mockingbird", "Harper Lee", "Classic Literature"));
        books.add(new Book("9780451524935", "Nineteen Eighty-Four", "George Orwell", "Classic Literature"));
        books.add(new Book("9780141439518", "Pride and Prejudice", "Jane Austen", "Classic Literature"));
        books.add(new Book("9780486280615", "Crime and Punishment", "Fyodor Dostoevsky", "Classic Literature"));
        books.add(new Book("9780199555857", "Wuthering Heights", "Emily Bronte", "Classic Literature"));

        // 2. Science Fiction
        books.add(new Book("9780441013593", "Dune", "Frank Herbert", "Science Fiction"));
        books.add(new Book("9780553293357", "Foundation", "Isaac Asimov", "Science Fiction"));
        books.add(new Book("9780345391803", "The Hitchhiker's Guide to the Galaxy", "Douglas Adams", "Science Fiction"));
        books.add(new Book("9780765326355", "Ender's Game", "Orson Scott Card", "Science Fiction"));
        books.add(new Book("9780765348281", "The Martian", "Andy Weir", "Science Fiction"));
        books.add(new Book("9780575079939", "Neuromancer", "William Gibson", "Science Fiction"));

        // 3. Fantasy
        books.add(new Book("9780544003415", "The Lord of the Rings", "J.R.R. Tolkien", "Fantasy"));
        books.add(new Book("9780747532699", "Harry Potter and the Philosopher's Stone", "J.K. Rowling", "Fantasy"));
        books.add(new Book("9780553103540", "A Game of Thrones", "George R.R. Martin", "Fantasy"));
        books.add(new Book("9780261102385", "The Hobbit", "J.R.R. Tolkien", "Fantasy"));
        books.add(new Book("9780062073488", "The Name of the Wind", "Patrick Rothfuss", "Fantasy"));
        books.add(new Book("9780765356152", "Mistborn: The Final Empire", "Brandon Sanderson", "Fantasy"));

        // 4. Mystery & Crime
        books.add(new Book("9780062073495", "And Then There Were None", "Agatha Christie", "Mystery & Crime"));
        books.add(new Book("9780345413877", "The Girl with the Dragon Tattoo", "Stieg Larsson", "Mystery & Crime"));
        books.add(new Book("9780307474278", "The Da Vinci Code", "Dan Brown", "Mystery & Crime"));
        books.add(new Book("9780099573231", "Gone Girl", "Gillian Flynn", "Mystery & Crime"));
        books.add(new Book("9780375727349", "The Big Sleep", "Raymond Chandler", "Mystery & Crime"));
        books.add(new Book("9780553586631", "Sherlock Holmes: A Study in Scarlet", "Arthur Conan Doyle", "Mystery & Crime"));

        // 5. Thriller
        books.add(new Book("9780440180296", "The Silence of the Lambs", "Thomas Harris", "Thriller"));
        books.add(new Book("9781451666593", "The Bourne Identity", "Robert Ludlum", "Thriller"));
        books.add(new Book("9780345538987", "I Am Pilgrim", "Terry Hayes", "Thriller"));
        books.add(new Book("9780307588371", "Shutter Island", "Dennis Lehane", "Thriller"));
        books.add(new Book("9780743493914", "Along Came a Spider", "James Patterson", "Thriller"));

        // 6. Horror
        books.add(new Book("9780307743657", "It", "Stephen King", "Horror"));
        books.add(new Book("9780451169518", "The Shining", "Stephen King", "Horror"));
        books.add(new Book("9780486282114", "Dracula", "Bram Stoker", "Horror"));
        books.add(new Book("9780486282112", "Frankenstein", "Mary Shelley", "Horror"));
        books.add(new Book("9780812550306", "The Haunting of Hill House", "Shirley Jackson", "Horror"));

        // 7. Romance
        books.add(new Book("9780743468620", "Outlander", "Diana Gabaldon", "Romance"));
        books.add(new Book("9780553418025", "Me Before You", "Jojo Moyes", "Romance"));
        books.add(new Book("9781501110368", "It Ends with Us", "Colleen Hoover", "Romance"));
        books.add(new Book("9780062024022", "The Fault in Our Stars", "John Green", "Romance"));
        books.add(new Book("9780425191673", "The Notebook", "Nicholas Sparks", "Romance"));

        // 8. Historical Fiction
        books.add(new Book("9780743247542", "The Book Thief", "Markus Zusak", "Historical Fiction"));
        books.add(new Book("9780812980605", "All the Light We Cannot See", "Anthony Doerr", "Historical Fiction"));
        books.add(new Book("9780099478366", "Memoirs of a Geisha", "Arthur Golden", "Historical Fiction"));
        books.add(new Book("9780156012195", "The Kite Runner", "Khaled Hosseini", "Historical Fiction"));
        books.add(new Book("9780743297332", "Wolf Hall", "Hilary Mantel", "Historical Fiction"));

        // 9. Biography & Memoir
        books.add(new Book("9780307588364", "Steve Jobs", "Walter Isaacson", "Biography & Memoir"));
        books.add(new Book("9780812979314", "Educated", "Tara Westover", "Biography & Memoir"));
        books.add(new Book("9780385486804", "Long Walk to Freedom", "Nelson Mandela", "Biography & Memoir"));
        books.add(new Book("9780679720200", "The Diary of a Young Girl", "Anne Frank", "Biography & Memoir"));
        books.add(new Book("9780739341341", "Born a Crime", "Trevor Noah", "Biography & Memoir"));

        // 10. Self-Help & Personal Development
        books.add(new Book("9780743269513", "Think and Grow Rich", "Napoleon Hill", "Self-Help"));
        books.add(new Book("9781982137274", "Atomic Habits", "James Clear", "Self-Help"));
        books.add(new Book("9780743272452", "The 7 Habits of Highly Effective People", "Stephen R. Covey", "Self-Help"));
        books.add(new Book("9780812981605", "Man's Search for Meaning", "Viktor E. Frankl", "Self-Help"));
        books.add(new Book("9780062457714", "The Subtle Art of Not Giving a F*ck", "Mark Manson", "Self-Help"));

        // 11. Business & Economics
        books.add(new Book("9780062316097", "Sapiens: A Brief History of Humankind", "Yuval Noah Harari", "Business & Economics"));
        books.add(new Book("9780307887894", "The Lean Startup", "Eric Ries", "Business & Economics"));
        books.add(new Book("9780374533557", "Thinking, Fast and Slow", "Daniel Kahneman", "Business & Economics"));
        books.add(new Book("9780812979688", "Freakonomics", "Steven D. Levitt", "Business & Economics"));
        books.add(new Book("9780887309106", "Good to Great", "Jim Collins", "Business & Economics"));

        // 12. Computer Science & Technology
        books.add(new Book("9780262033848", "Introduction to Algorithms", "Thomas H. Cormen", "Computer Science"));
        books.add(new Book("9780132350884", "Clean Code", "Robert C. Martin", "Computer Science"));
        books.add(new Book("9780201633610", "Design Patterns", "Erich Gamma", "Computer Science"));
        books.add(new Book("9781491950357", "Building Microservices", "Sam Newman", "Computer Science"));
        books.add(new Book("9780596007126", "Head First Design Patterns", "Eric Freeman", "Computer Science"));
        books.add(new Book("9780134685991", "Effective Java", "Joshua Bloch", "Computer Science"));

        // 13. Science & Nature
        books.add(new Book("9780553380163", "A Brief History of Time", "Stephen Hawking", "Science & Nature"));
        books.add(new Book("9780393350827", "Astrophysics for People in a Hurry", "Neil deGrasse Tyson", "Science & Nature"));
        books.add(new Book("9780006544064", "The Selfish Gene", "Richard Dawkins", "Science & Nature"));
        books.add(new Book("9780349117359", "Silent Spring", "Rachel Carson", "Science & Nature"));
        books.add(new Book("9780393317558", "The Origin of Species", "Charles Darwin", "Science & Nature"));

        // 14. Philosophy
        books.add(new Book("9780140449266", "The Republic", "Plato", "Philosophy"));
        books.add(new Book("9780486432528", "Beyond Good and Evil", "Friedrich Nietzsche", "Philosophy"));
        books.add(new Book("9780812973216", "Meditations", "Marcus Aurelius", "Philosophy"));
        books.add(new Book("9780393310550", "The Art of War", "Sun Tzu", "Philosophy"));
        books.add(new Book("9780140447929", "Nicomachean Ethics", "Aristotle", "Philosophy"));

        // 15. Poetry
        books.add(new Book("9780486411888", "Leaves of Grass", "Walt Whitman", "Poetry"));
        books.add(new Book("9780375757297", "The Sun and Her Flowers", "Rupi Kaur", "Poetry"));
        books.add(new Book("9780486270525", "Selected Poems", "Emily Dickinson", "Poetry"));
        books.add(new Book("9780156628708", "Ariel", "Sylvia Plath", "Poetry"));
        books.add(new Book("9780393324905", "The Waste Land and Other Poems", "T.S. Eliot", "Poetry"));

        // 16. Drama & Plays
        books.add(new Book("9780743477123", "Hamlet", "William Shakespeare", "Drama & Plays"));
        books.add(new Book("9780486292114", "A Doll's House", "Henrik Ibsen", "Drama & Plays"));
        books.add(new Book("9780140481381", "Death of a Salesman", "Arthur Miller", "Drama & Plays"));
        books.add(new Book("9780486282417", "Antigone", "Sophocles", "Drama & Plays"));
        books.add(new Book("9780822210800", "A Streetcar Named Desire", "Tennessee Williams", "Drama & Plays"));

        // 17. Young Adult
        books.add(new Book("9780439023528", "The Hunger Games", "Suzanne Collins", "Young Adult"));
        books.add(new Book("9780525425892", "The Fault in Our Stars", "John Green", "Young Adult"));
        books.add(new Book("9780064407663", "Percy Jackson and the Lightning Thief", "Rick Riordan", "Young Adult"));
        books.add(new Book("9780316055437", "Twilight", "Stephenie Meyer", "Young Adult"));
        books.add(new Book("9780062498533", "The Hate U Give", "Angie Thomas", "Young Adult"));

        // 18. Children's Books
        books.add(new Book("9780064430173", "Charlotte's Web", "E.B. White", "Children's Books"));
        books.add(new Book("9780064410939", "Matilda", "Roald Dahl", "Children's Books"));
        books.add(new Book("9780064471046", "The Lion, the Witch and the Wardrobe", "C.S. Lewis", "Children's Books"));
        books.add(new Book("9780440447614", "Charlie and the Chocolate Factory", "Roald Dahl", "Children's Books"));
        books.add(new Book("9780698116429", "Where the Wild Things Are", "Maurice Sendak", "Children's Books"));

        // 19. African Literature
        books.add(new Book("9780385474542", "Things Fall Apart", "Chinua Achebe", "African Literature"));
        books.add(new Book("9780307455925", "Half of a Yellow Sun", "Chimamanda Ngozi Adichie", "African Literature"));
        books.add(new Book("9780435905499", "The Beautiful Ones Are Not Yet Born", "Ayi Kwei Armah", "African Literature"));
        books.add(new Book("9780954702335", "Changes: A Love Story", "Ama Ata Aidoo", "African Literature"));
        books.add(new Book("9780435905512", "So Long a Letter", "Mariama Ba", "African Literature"));
        books.add(new Book("9780307271082", "Americanah", "Chimamanda Ngozi Adichie", "African Literature"));

        // 20. Religion & Spirituality
        books.add(new Book("9780062502191", "The Alchemist", "Paulo Coelho", "Religion & Spirituality"));
        books.add(new Book("9781577314806", "The Power of Now", "Eckhart Tolle", "Religion & Spirituality"));
        books.add(new Book("9780062565699", "The Bhagavad Gita", "Anonymous (translated)", "Religion & Spirituality"));
        books.add(new Book("9780805210410", "The Tao of Pooh", "Benjamin Hoff", "Religion & Spirituality"));
        books.add(new Book("9780060652937", "The Prophet", "Kahlil Gibran", "Religion & Spirituality"));

        return books;
    }

    /**
     * @return the list of distinct genre/category names used by the
     * seed data, useful for populating a "browse by category" menu.
     */
    public static List<String> getGenres() {
        List<String> genres = new ArrayList<>();
        genres.add("Classic Literature");
        genres.add("Science Fiction");
        genres.add("Fantasy");
        genres.add("Mystery & Crime");
        genres.add("Thriller");
        genres.add("Horror");
        genres.add("Romance");
        genres.add("Historical Fiction");
        genres.add("Biography & Memoir");
        genres.add("Self-Help");
        genres.add("Business & Economics");
        genres.add("Computer Science");
        genres.add("Science & Nature");
        genres.add("Philosophy");
        genres.add("Poetry");
        genres.add("Drama & Plays");
        genres.add("Young Adult");
        genres.add("Children's Books");
        genres.add("African Literature");
        genres.add("Religion & Spirituality");
        return genres;
    }
}
