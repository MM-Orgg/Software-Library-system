package edu.univ.lms.service.fine;

/**
 * Fine calculation strategy for DVDs.
 * DVDs are fined 3 NIS for each overdue day.
 */
public class DVDFineStrategy implements FineStrategy {

    /**
     * Computes the overdue fine for a DVD.
     *
     * @param overdueDays number of overdue days
     * @return total fine (3 NIS per day)
     */
    @Override
    public int calculateFine(int overdueDays) {
        return overdueDays * 3;
    }
}
