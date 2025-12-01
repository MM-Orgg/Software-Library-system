package edu.univ.lms.service.impl;

import edu.univ.lms.domain.User;
import edu.univ.lms.repository.UserRepository;
import edu.univ.lms.service.AuthService;
import org.junit.jupiter.api.*;

class InMemoryAuthServiceTest {

    @Test
    void testLoginSuccess() {
        UserRepository repo = new UserRepository();
        repo.add(new User("moh", "123"));

        AuthService auth = new InMemoryAuthService(repo);

        User u = auth.login("moh", "123");
        Assertions.assertNotNull(u);
        Assertions.assertTrue(auth.isLoggedIn("moh"));
    }

    @Test
    void testLoginWrongPassword() {
        UserRepository repo = new UserRepository();
        repo.add(new User("moh", "123"));

        AuthService auth = new InMemoryAuthService(repo);

        User u = auth.login("moh", "999");
        Assertions.assertNull(u);
    }

    @Test
    void testLoginUserNotFound() {
        UserRepository repo = new UserRepository();
        AuthService auth = new InMemoryAuthService(repo);

        User u = auth.login("x", "y");
        Assertions.assertNull(u);
    }

    @Test
    void testLogout() {
        UserRepository repo = new UserRepository();
        repo.add(new User("moh", "123"));

        AuthService auth = new InMemoryAuthService(repo);
        auth.login("moh", "123");
        auth.logout("moh");

        Assertions.assertFalse(auth.isLoggedIn("moh"));
    }
}
