package edu.univ.lms.service;

import edu.univ.lms.domain.User;

/**
 * Authentication service interface.
 * Provides basic login, logout, and session-check operations.
 */
public interface AuthService {

  /**
   * Attempts to authenticate the user with the given credentials.
   *
   * @param username the username
   * @param password the password
   * @return the authenticated User object, or null if authentication fails
   */
  User login(String username, String password);

  /**
   * Logs out the specified user by ending their active session.
   *
   * @param username the username to log out
   */
  void logout(String username);

  /**
   * Checks whether a given user is currently logged in.
   *
   * @param username the username to check
   * @return true if logged in, false otherwise
   */
  boolean isLoggedIn(String username);
}
