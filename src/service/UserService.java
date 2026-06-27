package service;

import exceptions.UserNotAuthorizedException;
import model.Admin;
import model.Librarian;
import model.Student;
import model.User;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Handles user accounts: login/authentication and user management.
 * Deliberately knows NOTHING about Book or borrowing — that separation
 * means UserService and LibraryService can be tested/changed independently.
 */
public class UserService {

    private final Map<String, User> users;

    public UserService() {
        this.users = new HashMap<>();
    }

    /**
     * Attempts to log in with a userId/password pair.
     * @return the matching User if credentials are correct, otherwise null.
     */
    public User login(String userId, String password) {
        User user = users.get(userId);
        if (user != null && user.checkPassword(password)) {
            return user;
        }
        return null;
    }

    public void registerStudent(String userId, String name, String password) {
        users.put(userId, new Student(userId, name, password));
    }

    /**
     * Registers an already-constructed User directly, bypassing all
     * permission checks. This exists for exactly two legitimate cases:
     *   1. Bootstrapping the very first Admin account when the system
     *      has no users yet (every other registration method requires
     *      an existing Admin as the requester — which is correct for
     *      ongoing use, but impossible on a completely empty system).
     *   2. Restoring User accounts that were loaded from a save file
     *      from a previous session (they were already authorized once;
     *      re-checking permissions during a restore makes no sense).
     * This is intentionally the ONE place in UserService where no
     * authorization is enforced — callers (Main, in this project) are
     * trusted to only use it for those two startup scenarios, never
     * for ordinary in-session registration.
     */
    public void registerExistingUser(User user) {
        users.put(user.getUserId(), user);
    }

    /**
     * Only an Admin can create Librarian or Admin accounts.
     */
    public void registerLibrarian(String userId, String name, String password, User requester)
            throws UserNotAuthorizedException {
        requireAdmin(requester, "register a librarian");
        users.put(userId, new Librarian(userId, name, password));
    }

    public void registerAdmin(String userId, String name, String password, User requester)
            throws UserNotAuthorizedException {
        requireAdmin(requester, "register an admin");
        users.put(userId, new Admin(userId, name, password));
    }

    public void removeUser(String userId, User requester) throws UserNotAuthorizedException {
        requireAdmin(requester, "remove a user");
        users.remove(userId);
    }

    public User getUserById(String userId) {
        return users.get(userId);
    }

    public List<User> getAllUsers() {
        return new ArrayList<>(users.values());
    }

    public boolean isEmpty() {
        return users.isEmpty();
    }

    private void requireAdmin(User requester, String action) throws UserNotAuthorizedException {
        if (!(requester instanceof Admin)) {
            throw new UserNotAuthorizedException(
                    requester.getName() + " (" + requester.getRole()
                            + ") is not authorized to " + action + ".");
        }
    }
}
