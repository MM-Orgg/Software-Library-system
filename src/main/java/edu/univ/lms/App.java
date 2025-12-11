package edu.univ.lms;

import edu.univ.lms.domain.*;
import edu.univ.lms.repository.*;
import edu.univ.lms.service.*;
import edu.univ.lms.service.impl.*;
import edu.univ.lms.observer.*;

import java.util.Scanner;
import java.util.logging.Logger;

public class App {

    // ------------------------- TEST MODE FLAG -------------------------
    public static boolean TEST_MODE = false;

    private static final Logger LOGGER = Logger.getLogger(App.class.getName());

    private static void print(String msg) {
        if (TEST_MODE) {
            System.out.println(msg);
        } else {
            LOGGER.info(msg);
        }
    }

    private static int readInt(Scanner sc) {
        if (!sc.hasNextInt()) return -1;
        return sc.nextInt();
    }

    private static void showLoginMenu() {
        print("\n===== Library System =====");
        print("1) Login");
        print("0) Exit");
        print("Choose: ");
    }

    private static void showMainMenu() {
        print("\n===== Main Menu =====");
        print("1) Search Item");
        print("2) Borrow Item");
        print("3) Pay Fine");
        print("4) View Overdue Report");
        print("5) Send Reminder Emails");
        print("6) Logout");
        print("7) Mark ALL my items as OVERDUE (TEST)");
        print("Choose: ");
    }

    private static User handleLogin(Scanner sc, AuthService authService) {
        print("Username: ");
        sc.nextLine();
        String u = sc.nextLine();

        print("Password: ");
        String p = sc.nextLine();

        User current = authService.login(u, p);
        if (current != null) print("Logged in successfully.");

        return current;
    }

    private static void handleMainMenuActions(int ch, Scanner sc,
                                              User current,
                                              LibraryService libraryService,
                                              BorrowingService borrowingService,
                                              FineService fineService,
                                              ReminderService reminderService,
                                              AuthService authService) {

        switch (ch) {

            case 1 -> {
                print("Enter title keyword: ");
                sc.nextLine();
                String title = sc.nextLine();
                print(libraryService.searchByTitle(title).toString());
            }

            case 2 -> {
                print("Enter Item ID: ");
                sc.nextLine();
                String id = sc.nextLine();
                MediaItem item = libraryService.searchById(id);

                if (item == null) {
                    print("Item not found.");
                } else {
                    boolean ok = borrowingService.borrowBook(current, item);
                    print("Borrow result = " + ok);
                }
            }

            case 3 -> {
                print("Your fine = " + current.getFine().getBalance());
                print("Amount to pay: ");
                int amount = readInt(sc);
                fineService.payFine(current, amount);
            }

            case 4 -> {
                borrowingService.checkOverdue(current);
                print(borrowingService.generateOverdueReport(current).toString());
                print("Your current fine balance = " + current.getFine().getBalance() + " NIS");
            }

            case 5 -> reminderService.sendOverdueReminders();

            case 6 -> {
                authService.logout(current.getUsername());
                print("Logged out.");
            }

            case 7 -> {
                if (current.getBorrowings().isEmpty()) {
                    print("You have no borrowings.");
                } else {
                    for (Borrowing b : current.getBorrowings()) b.forceOverdue();
                    print("All your items marked OVERDUE for testing.");
                }
            }

            default -> print("Invalid option.");
        }
    }

    // ------------------------- MAIN -------------------------

    public static void main(String[] args) {

        // --- Setup repositories ---
        UserRepository userRepo = new UserRepository();
        MediaRepository mediaRepo = new MediaRepository();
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

        // --- Sample user ---
        userRepo.add(new User("mohammad", "12345", "USER", "S12217533@stu.najah.edu"));

        // --- Seed media ---
        libraryService.addItem(new Book("111", "Clean Code", "Robert Martin"));
        libraryService.addItem(new Book("222", "Effective Java", "Joshua Bloch"));
        libraryService.addItem(new Book("333", "Design Patterns", "GoF"));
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
                    print("Goodbye!");
                    break;
                }

            } else {

                showMainMenu();
                int ch = readInt(sc);

                handleMainMenuActions(ch, sc, current, libraryService,
                        borrowingService, fineService, reminderService, authService);

                if (ch == 6) current = null;
            }
        }

        sc.close();
    }
}
