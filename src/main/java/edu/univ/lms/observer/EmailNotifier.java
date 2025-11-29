package edu.univ.lms.observer;

import edu.univ.lms.domain.User;
import edu.univ.lms.service.EmailService;

/**
 * A simple observer that uses EmailService to send
 * reminder messages to users.
 */
public class EmailNotifier implements Observer {

    private final EmailService emailService;

    /**
     * Creates a new EmailNotifier with the given email service.
     */
    public EmailNotifier(EmailService emailService) {
        this.emailService = emailService;
    }

    /**
     * Sends a reminder email to the user.
     */
    @Override
    public void notify(User user, String message) {
        emailService.sendEmail(
                user.getUsername() + "@gmail.com",
                "Library Reminder",
                message
        );
    }
}
