package edu.univ.lms.service;

/**
 * Provides functionality for sending overdue reminders
 * to users. The actual notification is delegated to
 * an Observer implementation such as EmailNotifier.
 */
public interface ReminderService {

    /**
     * Scans all users, checks for overdue items,
     * and sends reminder notifications when needed.
     */
    void sendOverdueReminders();
}
