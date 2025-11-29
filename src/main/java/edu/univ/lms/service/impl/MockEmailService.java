package edu.univ.lms.service.impl;

import edu.univ.lms.service.EmailService;

import java.util.ArrayList;
import java.util.List;

/**
 * Simple mock email service used for testing.
 * Stores sent messages in memory instead of sending real emails.
 */
public class MockEmailService implements EmailService {

    private final List<String> sentMessages = new ArrayList<>();

    @Override
    public void sendEmail(String to, String subject, String body) {
        String msg = "TO=" + to + ", SUBJECT=" + subject + ", BODY=" + body;
        sentMessages.add(msg);
        System.out.println("[MOCK EMAIL] " + msg);
    }

    public List<String> getSentMessages() {
        return sentMessages;
    }
}
