package edu.univ.lms.service.impl;

import edu.univ.lms.domain.Borrowing;
import edu.univ.lms.domain.User;
import edu.univ.lms.observer.Observer;
import edu.univ.lms.repository.UserRepository;
import edu.univ.lms.service.ReminderService;

/**
 * Simple reminder service that checks overdue items
 * for each user and notifies them using the provided observer.
 */
public class InMemoryReminderService implements ReminderService {

    private final UserRepository userRepo;
    private final Observer notifier;

    public InMemoryReminderService(UserRepository userRepo, Observer notifier) {
        this.userRepo = userRepo;
        this.notifier = notifier;
    }

    @Override
    public void sendOverdueReminders() {

        for (User user : userRepo.findAll()) {

            int overdueCount = 0;

            for (Borrowing b : user.getBorrowings()) {
                if (b.isOverdue()) {
                    overdueCount++;
                }
            }

            if (overdueCount > 0) {
                String msg = "You have " + overdueCount + " overdue book(s).";
                notifier.notify(user, msg);
            }
        }
    }
}
