package edu.univ.lms.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    @Test
    void testUserAuthentication() {
        User u = new User("m", "123");

        assertTrue(u.authenticate("123"));
        assertFalse(u.authenticate("111"));
    }

    @Test
    void testUserRole() {
        User admin = new User("a", "1", "ADMIN", "a@gmail.com");
        User user = new User("b", "2", "USER", "b@gmail.com");

        assertTrue(admin.isAdmin());
        assertFalse(user.isAdmin());
    }

    @Test
    void testBorrowingList() {
        User u = new User("m", "1");
        MediaItem b = new Book("111", "Clean", "Author");

        Borrowing br = new Borrowing(u, b);
        u.getBorrowings().add(br);

        assertEquals(1, u.getBorrowings().size());
        assertEquals(b, u.getBorrowings().get(0).getItem());
    }

    @Test
    void testEmail() {
        User u = new User("m", "1", "USER", "x@gmail.com");
        assertEquals("x@gmail.com", u.getEmail());
    }
}
