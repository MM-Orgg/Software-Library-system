package edu.univ.lms.domain;

/** بسيط لتمثيل المستخدم */
public class User {
  private final String username, role; // ADMIN or USER
  public User(String username, String role) { this.username = username; this.role = role; }
  public String getUsername() { return username; }
  public String getRole() { return role; }
  public boolean isAdmin() { return "ADMIN".equals(role); }
}
