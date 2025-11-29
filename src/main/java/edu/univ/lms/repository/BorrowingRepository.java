package edu.univ.lms.repository;

import edu.univ.lms.domain.Borrowing;
import java.util.ArrayList;
import java.util.List;

/**
 * A simple in-memory repository that stores all borrowing records.
 * Used by the borrowing service to track active and past borrowings.
 */
public class BorrowingRepository {

    private final List<Borrowing> borrowings = new ArrayList<>();

    /**
     * Saves a new borrowing entry.
     *
     * @param b the borrowing record to add
     */
    public void add(Borrowing b) {
        borrowings.add(b);
    }

    /**
     * Returns all stored borrowings.
     *
     * @return list of all borrowings
     */
    public List<Borrowing> findAll() {
        return borrowings;
    }
}
