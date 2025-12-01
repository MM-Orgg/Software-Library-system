package edu.univ.lms.service.impl;

import edu.univ.lms.domain.*;
import edu.univ.lms.repository.BorrowingRepository;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class InMemoryBorrowingServiceTest {

    @Test
    void testBorrowFailsWhenItemNotAvailable() {
        BorrowingRepository repo = new BorrowingRepository();
        InMemoryBorrowingService service = new InMemoryBorrowingService(repo);

        User u = new User("moh", "123");
        Book b = new Book("111", "Clean Code", "Martin");
        b.setAvailable(false);

        boolean result = service.borrowBook(u, b);
        assertFalse(result);
    }

    @Test
    void testBorrowFailsWhenUserHasFine() {
        BorrowingRepository repo = new BorrowingRepository();
        InMemoryBorrowingService service = new InMemoryBorrowingService(repo);

        User u = new User("moh", "123");
        u.getFine().add(20); // user has fine

        Book b = new Book("111", "Clean Code", "Martin");

        boolean result = service.borrowBook(u, b);
        assertFalse(result);
    }

    @Test
    void testBorrowFailsWhenUserHasOverdueItem() {
        BorrowingRepository repo = new BorrowingRepository();
        InMemoryBorrowingService service = new InMemoryBorrowingService(repo);

        User u = new User("moh", "123");
        Book b1 = new Book("111", "Clean Code", "Martin");
        Book b2 = new Book("222", "Effective Java", "Bloch");

        // Borrow first book
        Borrowing oldBorrow = new Borrowing(u, b1);
        oldBorrow.forceOverdue(); // mark overdue
        u.getBorrowings().add(oldBorrow);

        // Try borrow second book
        boolean result = service.borrowBook(u, b2);
        assertFalse(result);
    }

    @Test
    void testBorrowSuccess() {
        BorrowingRepository repo = new BorrowingRepository();
        InMemoryBorrowingService service = new InMemoryBorrowingService(repo);

        User u = new User("moh", "123");
        Book b = new Book("111", "Clean Code", "Martin");

        boolean result = service.borrowBook(u, b);

        assertTrue(result);
        assertFalse(b.isAvailable());
        assertEquals(1, u.getBorrowings().size());
        assertEquals(1, repo.findAll().size());
    }

    @Test
    void testCheckOverdueAddsFine() {
        BorrowingRepository repo = new BorrowingRepository();
        InMemoryBorrowingService service = new InMemoryBorrowingService(repo);

        User u = new User("moh", "123");
        Book b = new Book("111", "Clean Code", "Martin");

        Borrowing br = new Borrowing(u, b);
        br.forceOverdue(); // overdue = 5 days
        u.getBorrowings().add(br);

        service.checkOverdue(u);

        // Book fine = 10 NIS/day → 5 * 10 = 50
        assertEquals(50, u.getFine().getBalance());
    }

    @Test
    void testGenerateOverdueReport() {
        BorrowingRepository repo = new BorrowingRepository();
        InMemoryBorrowingService service = new InMemoryBorrowingService(repo);

        User u = new User("moh", "123");
        Book b = new Book("111", "Clean Code", "Martin");

        Borrowing br = new Borrowing(u, b);
        br.forceOverdue(); // 5 days
        u.getBorrowings().add(br);

        OverdueReport report = service.generateOverdueReport(u);

        assertEquals(u, report.getUser());
        assertEquals(1, report.getOverdueItems().size());
        assertTrue(report.getTotalFine() >= 50); // 5 * 10
    }
}
