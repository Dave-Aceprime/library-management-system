package exceptions;

/**
 * Thrown when a user attempts to borrow a book that is already
 * checked out by someone else. Checked (extends Exception, not
 * RuntimeException) on purpose — callers MUST handle the case
 * where a borrow attempt can fail; it shouldn't be possible to
 * forget to handle it.
 */
public class BookNotAvailableException extends Exception {

    public BookNotAvailableException(String message) {
        super(message);
    }
}
