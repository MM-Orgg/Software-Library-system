package edu.univ.lms.repository;

import edu.univ.lms.domain.User;
import java.util.ArrayList;
import java.util.List;

/**
 * A basic in-memory repository used to store system users.
 * Supports adding, searching, listing, and removing users.
 */
public class UserRepository {

    private final List<User> users = new ArrayList<>();

    /**
     * Adds a new user to the repository.
     *
     * @param user the user object to store
     */
    public void add(User user) {
        users.add(user);
    }

    /**
     * Returns all registered users.
     *
     * @return list of users
     */
    public List<User> findAll() {
        return users;
    }

    /**
     * Finds a user by their username.
     *
     * @param username the username to search for
     * @return matching User or null if not found
     */
    public User findByUsername(String username) {
        for (User u : users) {
            if (u.getUsername().equalsIgnoreCase(username)) {
                return u;
            }
        }
        return null;
    }

    /**
     * Removes a user from the repository.
     *
     * @param user the user to remove
     */
    public void remove(User user) {
        users.remove(user);
    }
}
