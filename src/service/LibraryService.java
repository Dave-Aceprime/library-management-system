package service;

import exceptions.BookNotAvailableException;
import exceptions.UserNotAuthorizedException;
import interfaces.Searchable;
import model.Book;
import model.Fine;
import model.Student;
import model.User;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Core business logic for the book catalog: add/remove books,
 * borrow/return, and search. This class does NOT print anything
 * to the console and does NOT read user input — that's ConsoleUI's
 * and Main's job. LibraryService only deals in data and rules.
 *
 * Books are stored in a HashMap keyed by ISBN for O(1) lookup
 * instead of an ArrayList, which would need an O(n) scan every
 * time we look up a specific book.
 */
public class LibraryService implements Searchable<Book> {

    private final Map<String, Book> catalog;

    public LibraryService() {
        this.catalog = new HashMap<>();
    }

    /**
     * Adds a new book to the catalog. Only Librarians/Admins should
     * be allowed to call this — enforced by checking permission level.
     */
    public void addBook(Book book, User requester) throws UserNotAuthorizedException {
        requirePermission(requester, 2, "add a book");
        catalog.put(book.getIsbn(), book);
    }

    /**
     * Removes a book from the catalog by ISBN.
     */
    public void removeBook(String isbn, User requester) throws UserNotAuthorizedException {
        requirePermission(requester, 2, "remove a book");
        catalog.remove(isbn);
    }

    /**
     * A student borrows a book. Throws BookNotAvailableException if
     * it's already checked out by someone else.
     */
    public void borrowBook(String isbn, Student student) throws BookNotAvailableException {
        Book book = catalog.get(isbn);
        if (book == null) {
            // Treated as "not available" from the borrower's point of view —
            // there's nothing to borrow either way.
            throw new BookNotAvailableException("No book found with ISBN: " + isbn);
        }
        book.borrow(); // throws BookNotAvailableException if already borrowed
        student.addBorrowedBook(isbn);
    }

    /**
     * A student returns a previously borrowed book. If the book is
     * overdue, a Fine is calculated and attached to the student's
     * fine history (real-life library behavior: returning a book
     * late costs you, even after it's back on the shelf).
     *
     * @return the Fine generated for this return. Will have
     *         amount == 0.00 (and isOverdue() == false) if the book
     *         was returned on time, so callers can simply check
     *         isOverdue() rather than null-checking.
     */
    public Fine returnBook(String isbn, Student student) {
        Book book = catalog.get(isbn);
        if (book != null) {
            book.returnItem();
        }

        LocalDate dueDate = student.removeBorrowedBook(isbn);
        if (dueDate == null) {
            // Student didn't actually have this book borrowed (e.g. a
            // bad ISBN was entered) — nothing overdue to charge.
            dueDate = LocalDate.now();
        }

        Fine fine = new Fine(student.getUserId(), isbn, dueDate, LocalDate.now());
        if (fine.isOverdue()) {
            student.addFine(fine);
        }
        return fine;
    }

    /**
     * Returns the full catalog as a list (used for "view all books").
     */
    public List<Book> getAllBooks() {
        return new ArrayList<>(catalog.values());
    }

    public Book getBookByIsbn(String isbn) {
        return catalog.get(isbn);
    }

    /**
     * Searches the catalog by title or author (case-insensitive,
     * partial match). Implements the Searchable<Book> contract.
     */
    @Override
    public List<Book> search(String query) {
        String lowerQuery = query.toLowerCase().trim();
        List<Book> results = new ArrayList<>();
        for (Book book : catalog.values()) {
            if (book.getTitle().toLowerCase().contains(lowerQuery)
                    || book.getAuthor().toLowerCase().contains(lowerQuery)
                    || book.getGenre().toLowerCase().contains(lowerQuery)
                    || book.getIsbn().toLowerCase().contains(lowerQuery)) {
                results.add(book);
            }
        }
        return results;
    }

    /**
     * Returns all books in a given genre/category (exact match,
     * case-insensitive). Useful for "browse by category" style menus.
     */
    public List<Book> getBooksByGenre(String genre) {
        List<Book> results = new ArrayList<>();
        for (Book book : catalog.values()) {
            if (book.getGenre().equalsIgnoreCase(genre.trim())) {
                results.add(book);
            }
        }
        return results;
    }

    /**
     * Real-life library rule: a student with too much unpaid fine
     * money owed is blocked from borrowing further books until they
     * pay down their balance. Threshold is intentionally the same
     * as Fine.MAX_FINE — i.e. "you can't owe more than one capped fine."
     */
    public boolean canBorrow(Student student) {
        return student.getTotalUnpaidFines() < Fine.MAX_FINE;
    }

    /**
     * A student borrows a book, but only if they're not blocked by
     * outstanding fines. Throws UserNotAuthorizedException with a
     * clear message if they owe too much, instead of silently failing.
     */
    public void borrowBook(String isbn, Student student, boolean enforceFineCheck)
            throws BookNotAvailableException, UserNotAuthorizedException {
        if (enforceFineCheck && !canBorrow(student)) {
            throw new UserNotAuthorizedException(
                    student.getName() + " owes GHS " + String.format("%.2f", student.getTotalUnpaidFines())
                            + " in unpaid fines and cannot borrow until this is settled.");
        }
        borrowBook(isbn, student);
    }

    /**
     * Marks one of a student's unpaid fines as paid, matched by ISBN.
     * Returns true if a matching unpaid fine was found and paid.
     */
    public boolean payFine(Student student, String isbn) {
        for (Fine fine : student.getFines()) {
            if (fine.getIsbn().equals(isbn) && !fine.isPaid()) {
                fine.markAsPaid();
                return true;
            }
        }
        return false;
    }

    /**
     * Centralized permission check so every privileged method enforces
     * authorization the same way, instead of repeating if-checks everywhere.
     */
    private void requirePermission(User requester, int minLevel, String action)
            throws UserNotAuthorizedException {
        if (requester.getPermissionLevel() < minLevel) {
            throw new UserNotAuthorizedException(
                    requester.getName() + " (" + requester.getRole()
                            + ") is not authorized to " + action + ".");
        }
    }
}
