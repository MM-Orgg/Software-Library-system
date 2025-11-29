package edu.univ.lms.service;

/**
 * Provides basic email-sending functionality.
 * Implementations may send real emails or mock them for testing.
 */
public interface EmailService {

    /**
     * Sends an email message.
     *
     * @param to      recipient address
     * @param subject email subject
     * @param body    email content
     */
    void sendEmail(String to, String subject, String body);
}
