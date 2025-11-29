package edu.univ.lms.service.impl;

import edu.univ.lms.domain.User;
import edu.univ.lms.repository.UserRepository;
import edu.univ.lms.service.AuthService;

import java.util.HashSet;
import java.util.Set;

/**
 * Simple in-memory implementation of the authentication service.
 * Maintains a small session list of logged-in users and
 * validates logins using the UserRepository.
 */
public class InMemoryAuthService implements AuthService {

  private final UserRepository userRepo;
  private final Set<String> loggedUsers = new HashSet<>();

  /**
   * Creates a new auth service that relies on
   * the provided user repository for credential lookup.
   *
   * @param userRepo repository storing system users
   */
  public InMemoryAuthService(UserRepository userRepo) {
    this.userRepo = userRepo;
  }

  /**
   * Attempts to authenticate a user using username and password.
   *
   * @param username the username to look up
   * @param password the password to verify
   * @return the matching User if successful, otherwise null
   */
  @Override
  public User login(String username, String password) {
    User u = userRepo.findByUsername(username);
    if (u == null) {
      System.out.println("User not found.");
      return null;
    }
    if (!u.authenticate(password)) {
      System.out.println("Invalid password.");
      return null;
    }

    loggedUsers.add(username);
    return u;
  }

  /**
   * Logs out the specified user by removing them
   * from the active session list.
   *
   * @param username the user to log out
   */
  @Override
  public void logout(String username) {
    loggedUsers.remove(username);
  }

  /**
   * Checks if a given username is currently logged in.
   *
   * @param username the username to check
   * @return true if logged in, false otherwise
   */
  @Override
  public boolean isLoggedIn(String username) {
    return loggedUsers.contains(username);
  }
}
