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

    // Required for AppTest — must print to System.out
    public static void print(String msg) {
        System.out.println(msg);   // AppTest captures this
        // LOGGER.info(msg);       // Uncomment if you still want logs
    }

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

        // Sample user
        userRepo.add(new User("mohammad", "12345", "USER", "S12217533@stu.najah.edu"));

        // Books
        libraryService.addItem(new Book("111", "Clean Code", "Robert Martin"));
        libraryService.addItem(new Book("222", "Effective Java", "Joshua Bloch"));
        libraryService.addItem(new Book("333", "Design Patterns", "GoF"));

        // CDs
        libraryService.addItem(new CD("CD1", "Top Hits", "Some Artist"));
        libraryService.addItem(new CD("CD2", "Classic Mix", "Various"));

        Scanner sc = new Scanner(System.in);
        User current = null;

        while (true) {

            // ====================== LOGIN ===========================
            if (current == null) {

                print("\n===== Library System =====");
                print("1) Login");
                print("0) Exit");
                print("Choose: ");

                int choice = sc.nextInt();
                sc.nextLine();

                if (choice == 1) {
                    print("Username: ");
                    String u = sc.nextLine();

                    print("Password: ");
                    String p = sc.nextLine();

                    current = authService.login(u, p);

                } else {
                    print("Goodbye!");
                    break;
                }

            } else {

                // ====================== MAIN MENU ===========================
                print("\n===== Main Menu =====");
                print("1) Search Item");
                print("2) Borrow Item");
                print("3) Pay Fine");
                print("4) View Overdue Report");
                print("5) Send Reminder Emails");
                print("6) Logout");
                print("7) Mark ALL my items as OVERDUE (TEST)");
                print("Choose: ");

                int ch = sc.nextInt();
                sc.nextLine();

                switch (ch) {

                    // ----- Search -----
                    case 1 -> {
                        print("Enter title keyword: ");
                        String title = sc.nextLine();
                        print(libraryService.searchByTitle(title).toString());
                    }

                    // ----- Borrow -----
                    case 2 -> {
                        print("Enter Item ID: ");
                        String id = sc.nextLine();

                        MediaItem item = libraryService.searchById(id);

                        if (item == null) {
                            print("Item not found.");
                        } else {
                            boolean ok = borrowingService.borrowBook(current, item);
                            print("Borrow result = " + ok);
                        }
                    }

                    // ----- Pay Fine -----
                    case 3 -> {
                        print("Your fine = " + current.getFine().getBalance());
                        print("Amount to pay: ");
                        int amount = sc.nextInt();
                        sc.nextLine();
                        fineService.payFine(current, amount);
                    }

                    // ----- Overdue Report -----
                    case 4 -> {
                        borrowingService.checkOverdue(current);
                        OverdueReport r = borrowingService.generateOverdueReport(current);
                        print(r.toString());
                        print("Your current fine balance = " + current.getFine().getBalance() + " NIS");
                    }

                    // ----- Send Reminders -----
                    case 5 -> reminderService.sendOverdueReminders();

                    // ----- Logout -----
                    case 6 -> {
                        authService.logout(current.getUsername());
                        current = null;
                        print("Logged out.");
                    }

                    // ----- Force Overdue -----
                    case 7 -> {
                        if (current.getBorrowings().isEmpty()) {
                            print("You have no borrowings.");
                        } else {
                            for (Borrowing b : current.getBorrowings()) {
                                b.forceOverdue();
                            }
                            print("All your items marked OVERDUE for testing.");
                        }
                    }

                    default -> print("Invalid option.");
                }
            }
        }

        sc.close();
    }
}
