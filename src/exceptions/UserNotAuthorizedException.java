package exceptions;

/**
 * Thrown when a user attempts an action their role does not permit
 * (e.g. a Student trying to add a new book to the catalog, which
 * only a Librarian or Admin should be able to do).
 */
public class UserNotAuthorizedException extends Exception {

    public UserNotAuthorizedException(String message) {
        super(message);
    }
}
