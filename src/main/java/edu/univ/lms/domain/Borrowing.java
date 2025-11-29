package edu.univ.lms.domain;

import java.time.LocalDate;

/**
 * Represents a borrowing instance linking a {@link User} with a {@link MediaItem}.
 * <p>
 * Each borrowing stores:
 * <ul>
 *   <li>The user who borrowed the item</li>
 *   <li>The media item (Book, CD, DVD...)</li>
 *   <li>The start date of the borrowing</li>
 *   <li>The due date depending on media type</li>
 * </ul>
 *
 * Borrowing periods (per sprint requirements):
 * <ul>
 *   <li><b>Books</b>: 28 days</li>
 *   <li><b>CDs</b>: 7 days</li>
 *   <li><b>Default</b>: 28 days</li>
 * </ul>
 *
 * Includes methods to check overdue status and compute overdue days.
 *
 * @author Mohammad
 * @version 1.0
 */
public class Borrowing {

	/** The user who borrowed the item. */
	private final User user;

	/** The borrowed media item (Book, CD, etc.). */
	private final MediaItem item;

	/** Start date of the borrowing. */
	private final LocalDate startDate;

	/** Calculated due date depending on media type. */
	private LocalDate dueDate;

	/**
	 * Creates a new borrowing record.
	 *
	 * @param user the user who borrowed the item
	 * @param item the media item being borrowed
	 */
	public Borrowing(User user, MediaItem item) {
		this.user = user;
		this.item = item;
		this.startDate = LocalDate.now();

		// Sprint 2 + Sprint 5 rules
		if (item instanceof CD) {
			this.dueDate = startDate.plusDays(7);   // CDs: 7 days
		} else {
			this.dueDate = startDate.plusDays(28);  // Books & others: 28 days
		}
	}

	/** @return the user who borrowed the item */
	public User getUser() {
		return user;
	}

	/** @return the borrowed media item */
	public MediaItem getItem() {
		return item;
	}

	/** @return the date borrowing started */
	public LocalDate getStartDate() {
		return startDate;
	}

	/** @return the due date for returning the item */
	public LocalDate getDueDate() {
		return dueDate;
	}

	/**
	 * Checks if the item is overdue.
	 *
	 * @return true if today is after the due date
	 */
	public boolean isOverdue() {
		return LocalDate.now().isAfter(dueDate);
	}

	/**
	 * Calculates how many days the item has been overdue.
	 *
	 * @return number of overdue days, or 0 if not overdue
	 */
	public int overdueDays() {
		if (!isOverdue()) return 0;

		return (int) java.time.temporal.ChronoUnit.DAYS.between(
				dueDate, LocalDate.now()
		);
	}

	/**
	 * Forces this borrowing to be overdue (for testing only).
	 * <p>
	 * Sets dueDate = today - 5 days.
	 */
	public void forceOverdue() {
		this.dueDate = LocalDate.now().minusDays(5);
	}
}
