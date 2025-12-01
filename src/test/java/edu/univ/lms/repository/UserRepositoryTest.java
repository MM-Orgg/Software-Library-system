package edu.univ.lms.repository;

import edu.univ.lms.domain.User;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserRepositoryTest {

    @Test
    void testAddAndFindAll() {
        UserRepository repo = new UserRepository();
        User u = new User("mohammad", "12345");

        repo.add(u);

        assertEquals(1, repo.findAll().size());
        assertTrue(repo.findAll().contains(u));
    }

    @Test
    void testFindByUsername() {
        UserRepository repo = new UserRepository();
        User u = new User("ali", "1111");

        repo.add(u);

        assertNotNull(repo.findByUsername("ALI"));
        assertNull(repo.findByUsername("unknown"));
    }

    @Test
    void testRemove() {
        UserRepository repo = new UserRepository();
        User u = new User("mohammad", "12345");
        repo.add(u);

        repo.remove(u);

        assertFalse(repo.findAll().contains(u));
        assertEquals(0, repo.findAll().size());
    }
}
