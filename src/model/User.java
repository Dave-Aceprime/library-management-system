package model;

/**
 * Abstract base class for anyone who uses the system.
 * Made abstract on purpose: a generic, role-less "User" should never
 * exist on its own — every real user IS a Student, Librarian, or Admin.
 * This is the textbook reason to reach for "abstract" instead of just
 * a plain concrete class: the type itself only makes sense as a category,
 * never as a standalone instance.
 *
 * getRole() and getPermissionLevel() are abstract — each subclass MUST
 * define its own behavior (polymorphism).
 */
public abstract class User {

    private final String userId;
    private final String name;
    private final String password;

    protected User(String userId, String name, String password) {
        this.userId = userId;
        this.name = name;
        this.password = password;
    }

    public String getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    /**
     * Package-private style check; not exposing the raw password getter
     * keeps the field properly encapsulated.
     */
    public boolean checkPassword(String attempt) {
        return this.password.equals(attempt);
    }

    /**
     * Exposes the stored password ONLY so FileManager can persist it
     * to disk between sessions. This is the one deliberate crack in
     * encapsulation in this whole project, and it's worth calling out
     * in a viva: a production system would never store or return a
     * plain-text password at all — it would store a hash (e.g. BCrypt)
     * and never expose it via a getter, only via checkPassword()-style
     * comparison.
     */
    public String getPassword() {
        return password;
    }

    /**
     * @return a human-readable role name (e.g. "Student", "Librarian", "Admin").
     * Each subclass overrides this — classic polymorphism: calling
     * user.getRole() gives a different answer depending on the actual
     * runtime type, even though the calling code just sees "User".
     */
    public abstract String getRole();

    /**
     * @return an integer permission level used by UserService to decide
     * what actions this user is allowed to perform. Higher = more access.
     */
    public abstract int getPermissionLevel();

    @Override
    public String toString() {
        return String.format("%s (%s) [%s]", name, userId, getRole());
    }
}
