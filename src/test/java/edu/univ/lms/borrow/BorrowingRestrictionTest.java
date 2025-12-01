package edu.univ.lms.borrow;

import edu.univ.lms.domain.Book;
import edu.univ.lms.domain.MediaItem;
import edu.univ.lms.domain.User;
import edu.univ.lms.repository.BorrowingRepository;
import edu.univ.lms.service.BorrowingService;
import edu.univ.lms.service.impl.InMemoryBorrowingService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BorrowingRestrictionTest {

    @Test
    void testBorrowBlockedIfOverdue() {

        User user = new User("mohammad", "12345", "USER", "a@gmail.com");
        MediaItem book = new Book("111", "Clean Code", "Robert Martin");

        BorrowingService borrowing = new InMemoryBorrowingService(new BorrowingRepository());

        borrowing.borrowBook(user, book);

        // نجبرها تصبح overdue
        user.getBorrowings().get(0).forceOverdue();

        boolean result = borrowing.borrowBook(user, new Book("222", "Java", "Someone"));

        assertFalse(result);
    }
}
