package edu.univ.lms.domain;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a system user in the Library Management System.
 * <p>
 * A {@code User} can:
 * <ul>
 *     <li>Borrow media items</li>
 *     <li>Accumulate and pay fines</li>
 *     <li>Receive overdue reminders</li>
 *     <li>Hold a role: {@code ADMIN} or {@code USER}</li>
 * </ul>
 * Each user also maintains an internal list of {@link Borrowing} records
 * and an associated {@link Fine} object that tracks their outstanding balance.
 * </p>
 *
 * @author Mohammad
 * @version 1.0
 */
public class User {

    /** Unique username for login and identification. */
    private final String username;

    /** Password for authentication. */
    private final String password;

    /** Role of the user: ADMIN or USER. */
    private final String role;

    /** Fine account associated with the user. */
    private final Fine fine = new Fine();

    /** List of active and historical borrowings. */
    private final List<Borrowing> borrowings = new ArrayList<>();

    private String email;

    // --------------------------------------------------------------------
    //  Constructors
    // --------------------------------------------------------------------

    /**
     * Creates a user with a specified role.
     *
     * @param username unique identifier
     * @param password login password
     * @param role     user role ("ADMIN" or "USER")
     * @param email     user email
     */
    public User(String username, String password, String role, String email) {
        this.username = username;
        this.password = password;
        this.role = role;
        this.email = email;
    }


    /**
     * Creates a regular user with role {@code USER}.
     *
     * @param username unique identifier
     * @param password login password
     */
    public User(String username, String password) {
        this.username = username;
        this.password = password;
        this.role = "USER"; // default role
    }

    // --------------------------------------------------------------------
    //  Getters
    // --------------------------------------------------------------------

    /**
     * Returns the username of the user.
     *
     * @return username string
     */
    public String getUsername() {
        return username;
    }

    /**
     * Returns the role of the user.
     *
     * @return user role
     */
    public String getRole() {
        return role;
    }

    /**
     * Returns the user's fine account.
     *
     * @return {@link Fine} object
     */
    public Fine getFine() {
        return fine;
    }

    /**
     * Returns all borrowings linked to this user.
     *
     * @return list of borrowings
     */
    public List<Borrowing> getBorrowings() {
        return borrowings;
    }

    // --------------------------------------------------------------------
    //  Logic
    // --------------------------------------------------------------------

    /**
     * Checks whether the user has admin privileges.
     *
     * @return true if user's role is ADMIN, otherwise false
     */
    public boolean isAdmin() {
        return "ADMIN".equalsIgnoreCase(role);
    }

    /**
     * Validates the user's password.
     *
     * @param password the password to compare
     * @return true if passwords match, otherwise false
     */
    public boolean authenticate(String password) {
        return this.password.equals(password);
    }

    /**
     * Returns the generated email for notifications.
     * (In Sprint 5, this is used by the ReminderService)
     *
     * @return email address for the user
     */
    public String getEmail() {
        return email;
    }
}
