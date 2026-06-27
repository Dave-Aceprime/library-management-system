package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * A Student can search, borrow, and return books, and view their own
 * borrowed list and fines. Lowest permission level in the system (1).
 *
 * borrowedBooks maps ISBN -> due date, so when a book is returned we
 * know exactly how overdue (if at all) it was, and can calculate a
 * Fine accordingly.
 */
public class Student extends User {

    private static final int PERMISSION_LEVEL = 1;
    public static final int LOAN_PERIOD_DAYS = 14; // standard 2-week loan

    private final Map<String, LocalDate> borrowedBooks; // isbn -> due date
    private final List<Fine> fines;

    public Student(String userId, String name, String password) {
        super(userId, name, password);
        this.borrowedBooks = new HashMap<>();
        this.fines = new ArrayList<>();
    }

    /**
     * Records that this student has borrowed a book, due back in
     * LOAN_PERIOD_DAYS days from today.
     */
    public void addBorrowedBook(String isbn) {
        borrowedBooks.put(isbn, LocalDate.now().plusDays(LOAN_PERIOD_DAYS));
    }

    /**
     * Removes a book from this student's currently-borrowed list
     * (called once it's been returned). Returns the due date it had,
     * so the caller can calculate a Fine if it's overdue.
     */
    public LocalDate removeBorrowedBook(String isbn) {
        return borrowedBooks.remove(isbn);
    }

    public LocalDate getDueDate(String isbn) {
        return borrowedBooks.get(isbn);
    }

    public boolean hasBorrowed(String isbn) {
        return borrowedBooks.containsKey(isbn);
    }

    public Map<String, LocalDate> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void addFine(Fine fine) {
        fines.add(fine);
    }

    public List<Fine> getFines() {
        return fines;
    }

    /**
     * Total amount this student currently owes across all unpaid fines.
     */
    public double getTotalUnpaidFines() {
        double total = 0.0;
        for (Fine fine : fines) {
            if (!fine.isPaid()) {
                total += fine.getAmount();
            }
        }
        return total;
    }

    @Override
    public String getRole() {
        return "Student";
    }

    @Override
    public int getPermissionLevel() {
        return PERMISSION_LEVEL;
    }
}
