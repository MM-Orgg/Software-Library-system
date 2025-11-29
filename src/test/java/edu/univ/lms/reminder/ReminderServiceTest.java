package edu.univ.lms.reminder;

import edu.univ.lms.domain.Book;
import edu.univ.lms.domain.User;
import edu.univ.lms.repository.UserRepository;
import edu.univ.lms.service.EmailService;
import edu.univ.lms.service.impl.InMemoryReminderService;
import edu.univ.lms.observer.EmailNotifier;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.time.LocalDate;

import static org.mockito.Mockito.*;

public class ReminderServiceTest {

    @Test
    void testReminderSendsEmailToOverdueUsers() throws Exception {

        // mock email service
        EmailService emailService = mock(EmailService.class);
        EmailNotifier notifier = new EmailNotifier(emailService);

        // repo with one user
        UserRepository repo = new UserRepository();
        User u = new User("moh","123","USER");
        repo.add(u);

        // book & borrow
        Book b = new Book("111","Java","Author");
        u.getBorrowings().add(new edu.univ.lms.domain.Borrowing(u,b));

        // force overdue
        Field f = u.getBorrowings().get(0).getClass().getDeclaredField("dueDate");
        f.setAccessible(true);
        f.set(u.getBorrowings().get(0), LocalDate.now().minusDays(3));

        // run service
        InMemoryReminderService service =
                new InMemoryReminderService(repo, notifier);

        service.sendOverdueReminders();

        // verify email was sent once
        verify(emailService, times(1))
                .sendEmail(eq(u.getEmail()), anyString(), anyString());
    }
}
