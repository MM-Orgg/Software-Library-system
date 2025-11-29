package edu.univ.lms.service.impl;

import edu.univ.lms.domain.User;
import edu.univ.lms.repository.UserRepository;
import edu.univ.lms.service.AuthService;
import edu.univ.lms.service.UserManagementService;

/**
 * Handles user removal operations with admin validation.
 */
public class InMemoryUserManagementService implements UserManagementService {

    private final AuthService authService;
    private final UserRepository userRepo;

    public InMemoryUserManagementService(AuthService authService, UserRepository userRepo) {
        this.authService = authService;
        this.userRepo = userRepo;
    }

    @Override
    public boolean unregisterUser(User admin, User target) {

        // Admin must be logged in
        if (!authService.isLoggedIn(admin.getUsername())) {
            System.out.println("Admin must be logged in.");
            return false;
        }

        // Admin must have ADMIN role
        if (!admin.isAdmin()) {
            System.out.println("Only admins can remove users.");
            return false;
        }

        // Must have no unpaid fines
        if (target.getFine().getBalance() > 0) {
            System.out.println("User cannot be removed due to unpaid fines.");
            return false;
        }

        // Must have no active borrowings
        if (!target.getBorrowings().isEmpty()) {
            System.out.println("User cannot be removed because they have active borrowings.");
            return false;
        }

        userRepo.remove(target);
        System.out.println("User removed successfully.");
        return true;
    }
}
