package edu.univ.lms.service.fine;

/**
 * Fine calculation strategy for CDs.
 * CDs are fined 20 NIS for each overdue day.
 */
public class CDFineStrategy implements FineStrategy {

    /**
     * Calculates the overdue fine for a CD.
     *
     * @param overdueDays number of days the CD is overdue
     * @return total fine amount (20 NIS per day)
     */
    @Override
    public int calculateFine(int overdueDays) {
        return overdueDays * 20;
    }
}
