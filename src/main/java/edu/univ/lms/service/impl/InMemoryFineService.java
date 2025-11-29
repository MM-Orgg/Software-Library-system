package edu.univ.lms.service.impl;

import edu.univ.lms.domain.User;
import edu.univ.lms.service.FineService;

/**
 * Basic in-memory implementation of fine payment logic.
 * Allows users to pay full or partial fines.
 */
public class InMemoryFineService implements FineService {

    /**
     * Pays part or all of the user's outstanding fine.
     *
     * @param user   the user paying the fine
     * @param amount the amount paid
     */
    @Override
    public void payFine(User user, int amount) {

        if (amount <= 0) {
            System.out.println("Amount must be positive.");
            return;
        }

        int balance = user.getFine().getBalance();

        if (balance == 0) {
            System.out.println("No fines to pay.");
            return;
        }

        if (amount > balance) {
            System.out.println("You are overpaying. Paying only required fine.");
            amount = balance;
        }

        user.getFine().pay(amount);

        System.out.println("Payment successful. Remaining fine: " + user.getFine().getBalance());
    }
}
