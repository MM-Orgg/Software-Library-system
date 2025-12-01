package edu.univ.lms.service.impl;

import edu.univ.lms.domain.Book;
import edu.univ.lms.domain.Borrowing;
import edu.univ.lms.domain.User;
import edu.univ.lms.observer.Observer;
import edu.univ.lms.repository.UserRepository;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class InMemoryReminderServiceTest {

    @Test
    void testSendReminderWhenOverdue() {

        UserRepository repo = new UserRepository();
        Observer notifier = mock(Observer.class);

        InMemoryReminderService service =
                new InMemoryReminderService(repo, notifier);

        User user = new User("moh", "123", "USER", "m@m.com");
        repo.add(user);

        Book b = new Book("111", "Clean Code", "Martin");
        Borrowing br = new Borrowing(user, b);
        br.forceOverdue();

        user.getBorrowings().add(br);

        service.sendOverdueReminders();

        verify(notifier, times(1))
                .notify(eq(user), contains("overdue"));
    }

    @Test
    void testSendReminder_NoOverdue() {
        UserRepository repo = new UserRepository();
        Observer notifier = mock(Observer.class);

        InMemoryReminderService service =
                new InMemoryReminderService(repo, notifier);

        User u = new User("moh", "123", "USER", "m@m.com");
        repo.add(u);

        service.sendOverdueReminders();

        verify(notifier, never()).notify(any(), any());
    }
}
