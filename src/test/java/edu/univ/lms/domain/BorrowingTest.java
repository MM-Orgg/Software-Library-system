package edu.univ.lms.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

class BorrowingTest {

    @Test
    void testBookBorrowingDueDate() {
        User u = new User("m", "1");
        MediaItem b = new Book("111", "Clean", "Author");

        Borrowing br = new Borrowing(u, b);

        assertEquals(LocalDate.now().plusDays(28), br.getDueDate());
    }

    @Test
    void testCDBorrowingDueDate() {
        User u = new User("m", "1");
        MediaItem cd = new CD("C1", "Hits", "Artist");

        Borrowing br = new Borrowing(u, cd);

        assertEquals(LocalDate.now().plusDays(7), br.getDueDate());
    }

    @Test
    void testForceOverdue() {
        User u = new User("m", "1");
        MediaItem b = new Book("111", "Clean", "Author");
        Borrowing br = new Borrowing(u, b);

        br.forceOverdue();

        assertTrue(br.isOverdue());
        assertEquals(5, br.overdueDays());
    }
}
