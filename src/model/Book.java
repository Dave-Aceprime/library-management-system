package model;

import exceptions.BookNotAvailableException;
import interfaces.Borrowable;

/**
 * Represents a single book in the library catalog.
 * Encapsulated: all fields private, accessed only via getters/setters.
 * A Book knows whether IT is available — it does NOT know who
 * borrowed it (that responsibility belongs to LibraryService, which
 * tracks the Book <-> Student relationship). Keeping that out of
 * Book keeps this class focused on one job.
 */
public class Book implements Borrowable {

    private final String isbn;
    private String title;
    private String author;
    private String genre;
    private boolean available;

    public Book(String isbn, String title, String author, String genre) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.available = true; // new books start available
    }

    // --- Getters / setters (encapsulation) ---

    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    // --- Borrowable implementation ---

    @Override
    public void borrow() throws BookNotAvailableException {
        if (!available) {
            throw new BookNotAvailableException(
                    "\"" + title + "\" (ISBN: " + isbn + ") is already borrowed.");
        }
        this.available = false;
    }

    @Override
    public void returnItem() {
        this.available = true;
    }

    @Override
    public boolean isAvailable() {
        return available;
    }

    @Override
    public String toString() {
        return String.format("[%s] \"%s\" by %s (%s) - %s",
                isbn, title, author, genre, available ? "Available" : "Borrowed");
    }
}
