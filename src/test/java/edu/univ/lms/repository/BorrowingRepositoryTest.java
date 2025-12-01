package edu.univ.lms.repository;

import edu.univ.lms.domain.Book;
import edu.univ.lms.domain.Borrowing;
import edu.univ.lms.domain.User;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BorrowingRepositoryTest {

    @Test
    void testAddAndFindAll() {
        BorrowingRepository repo = new BorrowingRepository();
        User u = new User("mohammad", "12345");
        Borrowing b = new Borrowing(u, new Book("111", "Clean Code", "Martin"));

        repo.add(b);

        assertEquals(1, repo.findAll().size());
        assertTrue(repo.findAll().contains(b));
    }
}
