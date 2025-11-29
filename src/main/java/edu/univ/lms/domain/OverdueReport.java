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
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Overdue report for user: ").append(user.getUsername()).append("\n");
        sb.append("Total fine: ").append(totalFine).append(" NIS\n");
        sb.append("Items:\n");

        for (Borrowing b : overdueItems) {
            sb.append(" - ")
                    .append(b.getItem().getTitle())
                    .append(" (")
                    .append(b.getItem().getClass().getSimpleName())
                    .append("), overdue days = ")
                    .append(b.overdueDays())
                    .append("\n");
        }

        return sb.toString();
    }
}
