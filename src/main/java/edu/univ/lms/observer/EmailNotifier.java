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

        String formattedBody =
                "Dear " + user.getUsername() + ",\n\n" +
                        "This is a friendly reminder from the Library Management System.\n\n" +
                        "Our records show that you currently have overdue items that require your attention:\n\n" +
                        message + "\n" +
                        "Please return the items as soon as possible to avoid additional fines.\n\n" +
                        "If you have already returned them, please ignore this message.\n\n" +
                        "Thank you for your cooperation.\n" +
                        "Library Management System";

        emailService.sendEmail(
                user.getEmail(),
                "📚 Library Overdue Notice – Action Required",
                formattedBody
        );
    }
}
