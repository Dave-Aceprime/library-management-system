package model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Represents a fine issued to a Student for returning a Book late.
 * Modeled as its own class (rather than a plain number on Student)
 * because a fine has its own lifecycle and its own data: which book,
 * how many days late, how much is owed, and whether it's been paid.
 * That's a textbook case for "this deserves to be a class."
 *
 * Real-world library policy modeled here: a small grace period,
 * then a flat daily rate per day overdue, capped at a maximum so a
 * single forgotten book can't generate an unbounded fine.
 */
public class Fine {

    public static final int GRACE_PERIOD_DAYS = 0;     // no grace period by default
    public static final double DAILY_RATE = 0.50;       // currency units per day late
    public static final double MAX_FINE = 20.00;        // cap per book

    private final String studentId;
    private final String isbn;
    private final LocalDate dueDate;
    private final LocalDate returnDate; // date it was actually returned (or today, if still out)
    private final double amount;
    private boolean paid;

    /**
     * Creates a Fine by calculating how overdue a book is.
     * If the book isn't actually late, amount will simply be 0.00 —
     * callers can check isOverdue() before deciding whether a Fine
     * record is even worth keeping.
     */
    public Fine(String studentId, String isbn, LocalDate dueDate, LocalDate returnDate) {
        this.studentId = studentId;
        this.isbn = isbn;
        this.dueDate = dueDate;
        this.returnDate = returnDate;
        this.amount = calculateAmount(dueDate, returnDate);
        this.paid = false;
    }

    private static double calculateAmount(LocalDate dueDate, LocalDate returnDate) {
        long daysLate = ChronoUnit.DAYS.between(dueDate, returnDate) - GRACE_PERIOD_DAYS;
        if (daysLate <= 0) {
            return 0.0;
        }
        double calculated = daysLate * DAILY_RATE;
        return Math.min(calculated, MAX_FINE);
    }

    public boolean isOverdue() {
        return amount > 0.0;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getIsbn() {
        return isbn;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public double getAmount() {
        return amount;
    }

    public boolean isPaid() {
        return paid;
    }

    public void markAsPaid() {
        this.paid = true;
    }

    @Override
    public String toString() {
        return String.format("Fine[student=%s, isbn=%s, due=%s, returned=%s, amount=%.2f, paid=%s]",
                studentId, isbn, dueDate, returnDate, amount, paid);
    }
}
