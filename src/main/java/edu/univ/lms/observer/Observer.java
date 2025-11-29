package edu.univ.lms.observer;

import edu.univ.lms.domain.User;

/**
 * An interface for classes that want to receive
 * notification messages about users.
 */
public interface Observer {

    /**
     * Called when a message should be sent to a user.
     *
     * @param user the user who will receive the message
     * @param message the content of the notification
     */
    void notify(User user, String message);
}
