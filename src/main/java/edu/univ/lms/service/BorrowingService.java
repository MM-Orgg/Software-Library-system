package edu.univ.lms.service;

import edu.univ.lms.domain.MediaItem;
import edu.univ.lms.domain.OverdueReport;
import edu.univ.lms.domain.User;

/**
 * Service interface responsible for handling borrowing operations.
 * Supports different media types and applies borrowing rules such as
 * overdue checks and fine calculation (via the Strategy pattern).
 */
public interface BorrowingService {

    /**
     * Attempts to borrow a media item for the given user.
     *
     * @param user the user borrowing the item
     * @param item the media item to borrow
     * @return true if the operation succeeds, false otherwise
     */
    boolean borrowBook(User user, MediaItem item);

    /**
     * Checks the user's borrowings and applies overdue fines if needed.
     *
     * @param user the user to check
     */
    void checkOverdue(User user);

    /**
     * Generates a detailed overdue report listing all overdue items
     * and the total accumulated fine.
     *
     * @param user the user to generate the report for
     * @return an OverdueReport instance
     */
    OverdueReport generateOverdueReport(User user);
}
