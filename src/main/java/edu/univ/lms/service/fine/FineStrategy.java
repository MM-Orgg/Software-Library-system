package edu.univ.lms.service.fine;

/**
 * Strategy interface for calculating overdue fines.
 * Each media type (Book, CD, DVD, etc.) provides its own fine rule.
 */
public interface FineStrategy {

    /**
     * Calculates the fine amount for a given number of overdue days.
     *
     * @param overdueDays number of days past due date
     * @return calculated fine amount
     */
    int calculateFine(int overdueDays);
}
