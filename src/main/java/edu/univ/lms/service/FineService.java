package edu.univ.lms.service;

import edu.univ.lms.domain.User;

/**
 * Defines operations related to user fine payments.
 * Allows partial or full fine settlement.
 */
public interface FineService {

    /**
     * Pays a specific amount toward the user's outstanding fine.
     *
     * @param user   the user paying the fine
     * @param amount amount to pay
     */
    void payFine(User user, int amount);
}
