package edu.univ.lms;

import edu.univ.lms.domain.*;
import edu.univ.lms.repository.*;
import edu.univ.lms.service.*;
import edu.univ.lms.service.impl.*;
import edu.univ.lms.observer.*;

import java.util.Scanner;
import java.util.logging.Logger;

public class App {

    private static final Logger LOGGER = Logger.getLogger(App.class.getName());

    public static void main(String[] args) {

        // --- Setup repositories ---
        UserRepository userRepo = new UserRepository();
        BorrowingRepository borrowingRepo = new BorrowingRepository();

        // --- Setup services ---
        AuthService authService = new InMemoryAuthService(userRepo);
        LibraryService libraryService = new InMemoryLibraryService();
        BorrowingService borrowingService = new InMemoryBorrowingService(borrowingRepo);
        FineService fineService = new InMemoryFineService();
        EmailService realEmail = new RealEmailService(
                "derghamdawa@gmail.com",
                "vbmy bcmr pcxv bbcs"
        );

        ReminderService reminderService =
                new InMemoryReminderService(userRepo, new EmailNotifier(realEmail));

        // --- Sample admin user ---
        userRepo.add(new User("mohammad", "12345", "USER", "S12217533@stu.najah.edu"));

        // --- Seed Books ---
        libraryService.addItem(new Book("111", "Clean Code", "Robert Martin"));
        libraryService.addItem(new Book("222", "Effective Java", "Joshua Bloch"));
        libraryService.addItem(new Book("333", "Design Patterns", "GoF"));

        // --- Seed CDs ---
        libraryService.addItem(new CD("CD1", "Top Hits", "Some Artist"));
        libraryService.addItem(new CD("CD2", "Classic Mix", "Various"));

        Scanner sc = new Scanner(System.in);
        User current = null;

        while (true) {

            if (current == null) {
                showLoginMenu();

                int choice = readInt(sc);

                if (choice == 1) {
                    current = handleLogin(sc, authService);
                } else {
                    LOGGER.info("Goodbye!");
                    break;
                }

            } else {
                showMainMenu();

                int ch = readInt(sc);
                handleMainMenuActions(ch, sc, current,
                        libraryService, borrowingService,
                        fineService, reminderService, authService);
            }
        }

        sc.close();
    }

    // -------------------- Helper Methods --------------------

    private static void showLoginMenu() {
        LOGGER.info("\n===== Library System =====");
        LOGGER.info("1) Login");
        LOGGER.info("0) Exit");
        LOGGER.info("Choose: ");
    }

    private static void showMainMenu() {
        LOGGER.info("\n===== Main Menu =====");
        LOGGER.info("1) Search Item");
        LOGGER.info("2) Borrow Item");
        LOGGER.info("3) Pay Fine");
        LOGGER.info("4) View Overdue Report");
        LOGGER.info("5) Send Reminder Emails");
        LOGGER.info("6) Logout");
        LOGGER.info("7) Mark ALL my items as OVERDUE (TEST)");
        LOGGER.info("Choose: ");
    }

    private static int readInt(Scanner sc) {
        int num = sc.nextInt();
        sc.nextLine();
        return num;
    }

    private static User handleLogin(Scanner sc, AuthService authService) {
        LOGGER.info("Username: ");
        String u = sc.nextLine();

        LOGGER.info("Password: ");
        String p = sc.nextLine();

        User user = authService.login(u, p);
        if (user != null) LOGGER.info("Logged in successfully.");

        return user;
    }

    private static void handleMainMenuActions(int ch, Scanner sc, User current,
                                              LibraryService libraryService,
                                              BorrowingService borrowingService,
                                              FineService fineService,
                                              ReminderService reminderService,
                                              AuthService authService) {

        switch (ch) {

            case 1 -> {
                LOGGER.info("Enter title keyword: ");
                String title = sc.nextLine();
                LOGGER.info(libraryService.searchByTitle(title).toString());
            }

            case 2 -> {
                LOGGER.info("Enter Item ID: ");
                String id = sc.nextLine();
                MediaItem item = libraryService.searchById(id);

                if (item == null) {
                    LOGGER.warning("Item not found.");
                } else {
                    boolean ok = borrowingService.borrowBook(current, item);
                    LOGGER.info("Borrow result = " + ok);
                }
            }

            case 3 -> {
                LOGGER.info("Your fine = " + current.getFine().getBalance());
                LOGGER.info("Amount to pay: ");
                int amount = readInt(sc);
                fineService.payFine(current, amount);
            }

            case 4 -> {
                borrowingService.checkOverdue(current);
                LOGGER.info(borrowingService.generateOverdueReport(current).toString());
                LOGGER.info("Your current fine balance = " +
                        current.getFine().getBalance() + " NIS");
            }

            case 5 -> reminderService.sendOverdueReminders();

            case 6 -> {
                authService.logout(current.getUsername());
                LOGGER.info("Logged out.");
                current = null;
            }

            case 7 -> {
                if (current.getBorrowings().isEmpty()) {
                    LOGGER.warning("You have no borrowings.");
                } else {
                    current.getBorrowings().forEach(Borrowing::forceOverdue);
                    LOGGER.info("All your items marked OVERDUE for testing.");
                }
            }

            default -> LOGGER.warning("Invalid option.");
        }
    }
}
