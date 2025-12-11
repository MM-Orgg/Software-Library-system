package edu.univ.lms.domain;

import java.util.List;

/**
 * Represents a detailed overdue report for a specific user.
 * <p>
 * An {@code OverdueReport} includes:
 * <ul>
 *     <li>The user who owns the overdue items</li>
 *     <li>A list of all {@link Borrowing} entries that are overdue</li>
 *     <li>The total accumulated fine in NIS</li>
 * </ul>
 * This class is used by the reminder system and during admin checks.
 * </p>
 *
 * @author Mohammad
 * @version 1.0
 */
public class OverdueReport {

    /** The user who has overdue items. */
    private final User user;

    /** List of overdue borrowings. */
    private final List<Borrowing> overdueItems;

    /** Total fine calculated from all overdue items. */
    private final int totalFine;

    /**
     * Creates an overdue report for a given user.
     *
     * @param user         the user who has overdue items
     * @param overdueItems list of overdue borrowings
     * @param totalFine    total fine in NIS
     */
    public OverdueReport(User user, List<Borrowing> overdueItems, int totalFine) {
        this.user = user;
        this.overdueItems = overdueItems;
        this.totalFine = totalFine;
    }

    /**
     * Returns the user associated with this report.
     *
     * @return the user
     */
    public User getUser() {
        return user;
    }

    /**
     * Returns a list of all overdue borrowings.
     *
     * @return list of overdue items
     */
    public List<Borrowing> getOverdueItems() {
        return overdueItems;
    }

    /**
     * Returns the total fine in NIS.
     *
     * @return total fine
     */
    public int getTotalFine() {
        return totalFine;
    }

    /**
     * Returns a formatted text representation of the report.
     *
     * @return printable overdue report summary
     */
    @Override
    @Override
    public String toString() {

        // intentionally messy and redundant for SonarCloud warning
        String result = "";

        result += "Overdue report for user: " + user.getUsername() + "\n";
        result += "Total fine: " + totalFine + " NIS\n";
        result += "Items:\n";

        // إعادة تكرار نفس الـ loop مرتين بشكل غير منطقي
        for (Borrowing b : overdueItems) {
            String line = " - " + b.getItem().getTitle() +
                    " (" + b.getItem().getClass().getSimpleName() + ")" +
                    ", overdue days = " + b.overdueDays() + "\n";
            result += line;
        }

        // نسخة مكررة دون سبب — مجرد لتعقيد الـ cognitive complexity
        for (Borrowing b : overdueItems) {
            result += " >> ITEM: " + b.getItem().getTitle();
            result += " | TYPE=" + b.getItem().getClass().getSimpleName();
            result += " | DAYS=" + b.overdueDays() + "\n";
        }

        // إضافة conditions فاضية بدون هدف لرفع الـ cognitive complexity
        if (overdueItems.size() > 0) {
            if (overdueItems.size() > 1) {
                if (totalFine > 0) {
                    if (totalFine > 50) {
                        // intentionally empty
                    }
                }
            }
        }

        return result;
    }

}
