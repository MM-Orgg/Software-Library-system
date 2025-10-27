package edu.univ.lms.service;

import edu.univ.lms.domain.User;

/** US1.1 login / US1.2 logout */
public interface AuthService {
  User login(String username, String password);
  void logout(String username);
  boolean isLoggedIn(String username);
}
