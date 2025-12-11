package edu.univ.lms.service.impl;

import edu.univ.lms.domain.*;
import edu.univ.lms.repository.BorrowingRepository;
import edu.univ.lms.service.BorrowingService;
import edu.univ.lms.service.fine.BookFineStrategy;
import edu.univ.lms.service.fine.CDFineStrategy;
import edu.univ.lms.service.fine.FineStrategy;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

/**
 * Simple in-memory implementation of borrowing logic.
 * Supports borrowing items, detecting overdue materials,
 * applying fine strategies, and generating overdue summaries.
 */
public class InMemoryBorrowingService implements BorrowingService {

    private static final Logger LOGGER = Logger.getLogger(InMemoryBorrowingService.class.getName());
    private final BorrowingRepository repo;

    /**
     * Creates a borrowing service using the provided repository.
     *
     * @param repo storage for all borrowings in the system
     */
    public InMemoryBorrowingService(BorrowingRepository repo) {
        this.repo = repo;
    }

    /**
     * Selects the appropriate fine strategy based on item type.
     *
     * @param item media item (Book, CD, ...)
     * @return FineStrategy implementation
     */
    private FineStrategy getStrategy(MediaItem item) {
        if (item instanceof CD) return new CDFineStrategy();       // 20 NIS/day
        if (item instanceof Book) return new BookFineStrategy();   // 10 NIS/day

        // Default rule (fallback)
        return days -> days * 10;
    }

    /**
     * Attempts to borrow a media item for a user, applying
     * borrowing restrictions such as overdue items or unpaid fines.
     *
     * @param user borrowing user
     * @param item media item
     * @return true if borrowing succeeds, otherwise false
     */
    @Override
    public boolean borrowBook(User user, MediaItem item) {

        if (!item.isAvailable()) {
            LOGGER.warning("Item is not available.");
            return false;
        }

        if (user.getFine().getBalance() > 0) {
            LOGGER.warning("You cannot borrow while you have unpaid fines.");
            return false;
        }

        for (Borrowing br : user.getBorrowings()) {
            if (br.isOverdue()) {
                LOGGER.warning("You cannot borrow while you have overdue items.");
                return false;
            }
        }

        Borrowing b = new Borrowing(user, item);
        user.getBorrowings().add(b);
        repo.add(b);
        item.setAvailable(false);

        return true;
    }

    /**
     * Checks overdue borrowings for the user and applies fines.
     *
     * @param user user to process
     */
    @Override
    public void checkOverdue(User user) {
        for (Borrowing b : user.getBorrowings()) {
            if (b.isOverdue()) {
                int days = b.overdueDays();
                FineStrategy strategy = getStrategy(b.getItem());
                int fine = strategy.calculateFine(days);
                user.getFine().add(fine);
            }
        }
    }

    /**
     * Builds an overdue summary containing overdue items
     * and total accumulated fine.
     *
     * @param user user to generate report for
     * @return OverdueReport instance
     */
    @Override
    public OverdueReport generateOverdueReport(User user) {
        List<Borrowing> overdueItems = new ArrayList<>();
        int totalFine = 0;

        for (Borrowing b : user.getBorrowings()) {
            if (b.isOverdue()) {
                overdueItems.add(b);

                int days = b.overdueDays();
                FineStrategy strategy = getStrategy(b.getItem());
                totalFine += strategy.calculateFine(days);
            }
        }

        return new OverdueReport(user, overdueItems, totalFine);
    }
}
