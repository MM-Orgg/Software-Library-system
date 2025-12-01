package edu.univ.lms.service.impl;

import edu.univ.lms.domain.User;
import edu.univ.lms.repository.UserRepository;
import edu.univ.lms.service.AuthService;
import edu.univ.lms.service.UserManagementService;
import org.junit.jupiter.api.*;

class InMemoryUserManagementServiceTest {

    @Test
    void testUnregister_NotLoggedIn() {
        UserRepository repo = new UserRepository();
        AuthService auth = new InMemoryAuthService(repo);
        UserManagementService ms = new InMemoryUserManagementService(auth, repo);

        User admin = new User("admin", "1", "ADMIN", "a@a.com");
        repo.add(admin);

        boolean ok = ms.unregisterUser(admin, admin);
        Assertions.assertFalse(ok);
    }

    @Test
    void testUnregister_NotAdmin() {
        UserRepository repo = new UserRepository();
        User user = new User("u", "1");
        repo.add(user);

        AuthService auth = new InMemoryAuthService(repo);
        auth.login("u", "1");

        UserManagementService ms = new InMemoryUserManagementService(auth, repo);

        boolean ok = ms.unregisterUser(user, user);
        Assertions.assertFalse(ok);
    }

    @Test
    void testUnregister_HasFines() {
        UserRepository repo = new UserRepository();

        User admin = new User("admin", "1", "ADMIN", "a@a.com");
        User target = new User("u", "1");

        repo.add(admin);
        repo.add(target);

        target.getFine().add(20);

        AuthService auth = new InMemoryAuthService(repo);
        auth.login("admin", "1");

        UserManagementService ms = new InMemoryUserManagementService(auth, repo);

        Assertions.assertFalse(ms.unregisterUser(admin, target));
    }

    @Test
    void testUnregister_HasBorrowings() {
        UserRepository repo = new UserRepository();

        User admin = new User("admin", "1", "ADMIN", "a@a.com");
        User target = new User("u", "1");

        repo.add(admin);
        repo.add(target);

        target.getBorrowings().add(null); // simulate borrowing

        AuthService auth = new InMemoryAuthService(repo);
        auth.login("admin", "1");

        UserManagementService ms = new InMemoryUserManagementService(auth, repo);

        Assertions.assertFalse(ms.unregisterUser(admin, target));
    }

    @Test
    void testUnregister_Success() {
        UserRepository repo = new UserRepository();

        User admin = new User("admin", "1", "ADMIN", "a@a.com");
        User target = new User("u", "1");

        repo.add(admin);
        repo.add(target);

        AuthService auth = new InMemoryAuthService(repo);
        auth.login("admin", "1");

        UserManagementService ms = new InMemoryUserManagementService(auth, repo);

        Assertions.assertTrue(ms.unregisterUser(admin, target));
    }
}
