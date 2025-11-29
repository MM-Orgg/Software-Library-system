package edu.univ.lms.service.fine;

/**
 * Fine calculation strategy for books.
 * Books are fined 10 NIS for each overdue day.
 */
public class BookFineStrategy implements FineStrategy {

    /**
     * Calculates the fine for a book based on overdue days.
     *
     * @param overdueDays number of days the item is overdue
     * @return total fine amount (10 NIS per day)
     */
    @Override
    public int calculateFine(int overdueDays) {
        return overdueDays * 10;
    }
}
