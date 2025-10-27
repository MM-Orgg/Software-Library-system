package edu.univ.lms;

import edu.univ.lms.service.AuthService;
import edu.univ.lms.service.impl.InMemoryAuthService;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AuthServiceTest {
  @Test void login_success_and_logout() {
    AuthService s = new InMemoryAuthService();
    var user = s.login("admin","admin123");
    assertTrue(user.isAdmin());
    assertTrue(s.isLoggedIn("admin"));
    s.logout("admin");
    assertFalse(s.isLoggedIn("admin"));
  }

  @Test void login_fail() {
    AuthService s = new InMemoryAuthService();
    assertThrows(IllegalArgumentException.class, () -> s.login("admin","wrong"));
  }
}