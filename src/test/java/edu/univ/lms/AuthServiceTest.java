package edu.univ.lms;

import edu.univ.lms.domain.User;
import edu.univ.lms.repository.UserRepository;
import edu.univ.lms.service.AuthService;
import edu.univ.lms.service.impl.InMemoryAuthService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AuthServiceTest {

  @Test
  void testLoginSuccess() {
    UserRepository repo = new UserRepository();
    AuthService svc = new InMemoryAuthService(repo);

    User u = new User("admin", "1234", "ADMIN");
    repo.add(u);

    User result = svc.login("admin", "1234");

    assertNotNull(result);
    assertEquals("admin", result.getUsername());
  }

  @Test
  void testLoginFail() {
    UserRepository repo = new UserRepository();
    AuthService svc = new InMemoryAuthService(repo);

    User result = svc.login("notExist", "1234");

    assertNull(result);
  }
}
