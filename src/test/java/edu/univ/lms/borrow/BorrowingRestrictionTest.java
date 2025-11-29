package edu.univ.lms.borrow;

import edu.univ.lms.domain.Book;
import edu.univ.lms.domain.User;
import edu.univ.lms.repository.BorrowingRepository;
import edu.univ.lms.service.impl.InMemoryBorrowingService;
import org.junit.jupiter.api.Test;
import java.lang.reflect.Field;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

public class BorrowingRestrictionTest {

    @Test
    void testCannotBorrowWhenOverdue() throws Exception {
        User u = new User("moh", "123", "USER");
        Book b1 = new Book("111", "TestBook", "Author");
        Book b2 = new Book("222", "Second", "A2");

        InMemoryBorrowingService service =
                new InMemoryBorrowingService(new BorrowingRepository());

        // borrow first book
        assertTrue(service.borrowBook(u, b1));

        // force overdue 5 days
        Field f = u.getBorrowings().get(0).getClass().getDeclaredField("dueDate");
        f.setAccessible(true);
        f.set(u.getBorrowings().get(0), LocalDate.now().minusDays(5));

        // try borrowing second book → should fail
        assertFalse(service.borrowBook(u, b2));
    }
}
