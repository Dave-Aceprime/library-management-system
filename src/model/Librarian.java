package model;

/**
 * A Librarian can do everything a Student can, PLUS manage the book
 * catalog (add/remove/edit books) and view borrowing reports.
 * Mid permission level (2).
 */
public class Librarian extends User {

    private static final int PERMISSION_LEVEL = 2;

    public Librarian(String userId, String name, String password) {
        super(userId, name, password);
    }

    @Override
    public String getRole() {
        return "Librarian";
    }

    @Override
    public int getPermissionLevel() {
        return PERMISSION_LEVEL;
    }
}
