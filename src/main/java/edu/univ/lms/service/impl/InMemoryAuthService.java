package edu.univ.lms.service.impl;

import edu.univ.lms.domain.User;
import edu.univ.lms.service.AuthService;
import java.util.*;

public class InMemoryAuthService implements AuthService {
  private final Map<String,String> creds = new HashMap<>();
  private final Map<String,User> users = new HashMap<>();
  private final Set<String> sessions = new HashSet<>();

  public InMemoryAuthService() {
    creds.put("admin","admin123");
    users.put("admin", new User("admin","ADMIN"));
  }

  @Override public User login(String u, String p) {
    if (!Objects.equals(creds.get(u), p)) throw new IllegalArgumentException("Invalid credentials");
    sessions.add(u);
    return users.get(u);
  }

  @Override public void logout(String u) { sessions.remove(u); }

  @Override public boolean isLoggedIn(String u) { return sessions.contains(u); }
}