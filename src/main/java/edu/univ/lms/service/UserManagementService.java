package edu.univ.lms.service;

import edu.univ.lms.domain.User;

/**
 * Provides user-management operations available
 * only for administrators. Includes the ability
 * to remove users after verifying that they have
 * no unpaid fines or active borrowings.
 */
public interface UserManagementService {

    /**
     * Attempts to unregister the target user.
     * Only admins can perform this action.
     *
     * @param admin  the administrator performing the action
     * @param target the user to be removed
     * @return true if removal succeeds, false otherwise
     */
    boolean unregisterUser(User admin, User target);
}
