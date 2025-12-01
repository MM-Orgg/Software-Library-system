package edu.univ.lms.reminder;

import edu.univ.lms.domain.Book;
import edu.univ.lms.domain.Borrowing;
import edu.univ.lms.domain.User;
import edu.univ.lms.observer.EmailNotifier;
import edu.univ.lms.repository.UserRepository;
import edu.univ.lms.service.EmailService;
import edu.univ.lms.service.ReminderService;
import edu.univ.lms.service.impl.InMemoryReminderService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ReminderServiceTest {

    static class FakeEmail implements EmailService {
        boolean sent = false;

        @Override
        public void sendEmail(String to, String subject, String body) {
            sent = true;
        }
    }

    @Test
    void testReminderSentWhenOverdue() {

        UserRepository repo = new UserRepository();

        User u = new User("user", "111", "USER", "u@gmail.com");

        // إنشاء Borrowing وربطه باليوزر
        Borrowing b = new Borrowing(u, new Book("111", "Clean Code", "Martin"));
        b.forceOverdue(); // نجعله overdue

        // إضافته على قائمة اليوزر
        u.getBorrowings().add(b);

        repo.add(u);

        FakeEmail fake = new FakeEmail();
        ReminderService reminder =
                new InMemoryReminderService(repo, new EmailNotifier(fake));

        reminder.sendOverdueReminders();

        assertTrue(fake.sent);
    }
}
