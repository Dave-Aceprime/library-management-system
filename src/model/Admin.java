package model;

/**
 * An Admin has the highest permission level — everything a Librarian
 * can do, PLUS manage user accounts (create/remove/promote users).
 * Highest permission level (3).
 */
public class Admin extends User {

    private static final int PERMISSION_LEVEL = 3;

    public Admin(String userId, String name, String password) {
        super(userId, name, password);
    }

    @Override
    public String getRole() {
        return "Admin";
    }

    @Override
    public int getPermissionLevel() {
        return PERMISSION_LEVEL;
    }
}
