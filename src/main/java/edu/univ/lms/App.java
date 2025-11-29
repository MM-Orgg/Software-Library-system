package edu.univ.lms;

import edu.univ.lms.domain.Book;
import edu.univ.lms.domain.CD;
import edu.univ.lms.domain.User;

import edu.univ.lms.repository.BookRepository;
import edu.univ.lms.repository.BorrowingRepository;
import edu.univ.lms.repository.UserRepository;

import edu.univ.lms.service.AuthService;
import edu.univ.lms.service.BorrowingService;
import edu.univ.lms.service.LibraryService;
import edu.univ.lms.service.FineService;
import edu.univ.lms.service.EmailService;
import edu.univ.lms.service.ReminderService;

import edu.univ.lms.service.impl.InMemoryAuthService;
import edu.univ.lms.service.impl.InMemoryBorrowingService;
import edu.univ.lms.service.impl.InMemoryLibraryService;
import edu.univ.lms.service.impl.InMemoryFineService;
import edu.univ.lms.service.impl.MockEmailService;
import edu.univ.lms.service.impl.InMemoryReminderService;

import edu.univ.lms.observer.EmailNotifier;
import edu.univ.lms.observer.Observer;

import edu.univ.lms.service.UserManagementService;
import edu.univ.lms.service.impl.InMemoryUserManagementService;
import edu.univ.lms.domain.OverdueReport;
/**
 * Entry point of the Library Management System application.
 * Demonstrates core features such as login, borrowing, fine payment,
 * overdue reminders, and media extensions.
 *
 * @author Mohammad
 * @version 1.0
 */
/**
 * Main application class for the Library System.
 * Runs the demo workflow.
 */

public class App {
    /**
     * Main method that runs the demo workflow for all sprints.
     *
     * @param args command-line arguments
     * @throws Exception for reflection operations during overdue testing
     */

    public static void main(String[] args) throws Exception {

        // --- Create Repositories ---
        UserRepository userRepo = new UserRepository();
        BookRepository bookRepo = new BookRepository();
        BorrowingRepository borrowingRepo = new BorrowingRepository();

        // --- Create Services ---
        AuthService authService = new InMemoryAuthService(userRepo);
        LibraryService libraryService = new InMemoryLibraryService(bookRepo);
        BorrowingService borrowingService = new InMemoryBorrowingService(borrowingRepo);
        FineService fineService = new InMemoryFineService();

        // --- Sample User ---
        User admin = new User("admin", "1234", "ADMIN");
        userRepo.add(admin);

        // --- Sample Books ---
        Book b1 = new Book("111", "Clean Code", "Robert Martin");
        Book b2 = new Book("222", "Effective Java", "Joshua Bloch");

        libraryService.addBook(b1);
        libraryService.addBook(b2);

        // --- Login ---
        System.out.println("\nLogging in...");
        authService.login("admin", "1234");

        // --- Search Demo ---
        System.out.println("\nSearching for title 'Clean Code'");
        System.out.println(libraryService.searchByTitle("Clean Code"));

        // --- Borrow Book ---
        System.out.println("\nTrying to borrow 'Clean Code'");
        boolean ok = borrowingService.borrowBook(admin, b1);
        System.out.println("Borrow result = " + ok);

        // --- Fine Demo ---
        admin.getFine().add(50);
        System.out.println("Initial fine = " + admin.getFine().getBalance());
        fineService.payFine(admin, 20);
        fineService.payFine(admin, 50);

        // --- Force Overdue (Book) ---
        System.out.println("\n--- Forcing overdue for testing reminders ---");
        admin.getBorrowings().get(0).forceOverdue();

        // --- Reminder Demo ---
        EmailService emailService = new MockEmailService();
        Observer emailNotifier = new EmailNotifier(emailService);
        ReminderService reminderService =
                new InMemoryReminderService(userRepo, emailNotifier);

        System.out.println("\n--- Sending reminders ---");
        reminderService.sendOverdueReminders();
// --- Sprint 5.3: Mixed media overdue report ---
        System.out.println("\n--- Overdue report (books + CDs) ---");
        OverdueReport report = borrowingService.generateOverdueReport(admin);
        System.out.println(report);

        // --- Sprint 5: Borrow CD ---
        System.out.println("\n--- Borrowing CD (Sprint 5) ---");
        CD cd1 = new CD("CD-1", "Top Hits", "Some Artist");
        boolean cdOk = borrowingService.borrowBook(admin, cd1);
        System.out.println("Borrow CD result = " + cdOk);

        // --- Sprint 4: Unregister User ---
        UserManagementService userManagement =
                new InMemoryUserManagementService(authService, userRepo);

        System.out.println("\n--- Trying to remove admin ---");
        userManagement.unregisterUser(admin, admin);
    }
}
