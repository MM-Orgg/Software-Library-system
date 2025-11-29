package edu.univ.lms.domain;

/**
 * Represents the fine balance associated with a user in the library system.
 * <p>
 * A fine increases when an item becomes overdue and decreases when the user pays.
 * The balance can never go below zero.
 * </p>
 *
 * <strong>Operations:</strong>
 * <ul>
 *     <li>{@link #add(int)} — increase fine by a given amount</li>
 *     <li>{@link #pay(int)} — pay part or all of the fine</li>
 *     <li>{@link #getBalance()} — retrieve current fine balance</li>
 * </ul>
 *
 * @author Mohammad
 * @version 1.0
 */
public class Fine {

    /** Current total fine balance (in NIS). */
    private int balance = 0;

    /**
     * Returns the current fine balance.
     *
     * @return the total fine amount owed
     */
    public int getBalance() {
        return balance;
    }

    /**
     * Increases the fine balance by the specified amount.
     *
     * @param amount the fine to add (must be positive)
     */
    public void add(int amount) {
        balance += amount;
    }

    /**
     * Reduces the fine balance by the specified amount.
     * The final balance cannot go below zero.
     *
     * @param amount the amount being paid
     */
    public void pay(int amount) {
        balance = Math.max(0, balance - amount);
    }
}
