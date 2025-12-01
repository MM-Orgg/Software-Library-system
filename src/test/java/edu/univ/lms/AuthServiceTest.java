package edu.univ.lms;

import edu.univ.lms.domain.User;
import edu.univ.lms.repository.UserRepository;
import edu.univ.lms.service.AuthService;
import edu.univ.lms.service.impl.InMemoryAuthService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AuthServiceTest {

  @Test
  void testValidLogin() {
    UserRepository repo = new UserRepository();
    repo.add(new User("mohammad", "12345", "USER", "test@gmail.com"));

    AuthService auth = new InMemoryAuthService(repo);

    User result = auth.login("mohammad", "12345");

    assertNotNull(result);
    assertEquals("mohammad", result.getUsername());
  }

  @Test
  void testInvalidLogin() {
    UserRepository repo = new UserRepository();
    repo.add(new User("mohammad", "12345", "USER", "a@gmail.com"));

    AuthService auth = new InMemoryAuthService(repo);

    User result = auth.login("wrong", "111");

    assertNull(result);
  }
}
