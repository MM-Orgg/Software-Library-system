package edu.univ.lms;

import edu.univ.lms.domain.*;
import edu.univ.lms.repository.*;
import edu.univ.lms.service.*;
import edu.univ.lms.service.impl.*;
import edu.univ.lms.observer.*;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        // --- Setup repositories ---
        UserRepository userRepo = new UserRepository();
        MediaRepository mediaRepo = new MediaRepository();  // ← بدل BookRepository
        BorrowingRepository borrowingRepo = new BorrowingRepository();

        // --- Setup services ---
        AuthService authService = new InMemoryAuthService(userRepo);
        LibraryService libraryService = new InMemoryLibraryService();
        BorrowingService borrowingService = new InMemoryBorrowingService(borrowingRepo);
        FineService fineService = new InMemoryFineService();
        EmailService realEmail = new RealEmailService(
                "derghamdawa@gmail.com",
                "vbmy bcmr pcxv bbcs"     // كلمة المرور التي أعطاها لك جوجل (16 حرف)
        );

        ReminderService reminderService =
                new InMemoryReminderService(userRepo, new EmailNotifier(realEmail));


        // --- Sample admin user ---
        userRepo.add(new User("mohammad", "12345", "USER", "S12217533@stu.najah.edu"));

        // --- Seed sample Books ---
        libraryService.addItem(new Book("111", "Clean Code", "Robert Martin"));
        libraryService.addItem(new Book("222", "Effective Java", "Joshua Bloch"));
        libraryService.addItem(new Book("333", "Design Patterns", "GoF"));

        // --- Seed sample CDs ---
        libraryService.addItem(new CD("CD1", "Top Hits", "Some Artist"));
        libraryService.addItem(new CD("CD2", "Classic Mix", "Various"));



        Scanner sc = new Scanner(System.in);
        User current = null;

        while (true) {

            // ====================== LOGIN ===========================
            if (current == null) {

                System.out.println("\n===== Library System =====");
                System.out.println("1) Login");
                System.out.println("0) Exit");
                System.out.print("Choose: ");

                int choice = sc.nextInt();
                sc.nextLine();

                if (choice == 1) {
                    System.out.print("Username: ");
                    String u = sc.nextLine();

                    System.out.print("Password: ");
                    String p = sc.nextLine();

                    current = authService.login(u, p);
                    if (current != null)
                        System.out.println("Logged in successfully.");
                } else {
                    System.out.println("Goodbye!");
                    break;
                }

            } else {

                // ====================== MAIN MENU ===========================
                System.out.println("\n===== Main Menu =====");
                System.out.println("1) Search Item");
                System.out.println("2) Borrow Item");
                System.out.println("3) Pay Fine");
                System.out.println("4) View Overdue Report");
                System.out.println("5) Send Reminder Emails");
                System.out.println("6) Logout");
                System.out.println("7) Mark ALL my items as OVERDUE (TEST)");
                System.out.print("Choose: ");

                int ch = sc.nextInt();
                sc.nextLine();

                switch (ch) {

                    // ----- Search -----
                    case 1:
                        System.out.print("Enter title keyword: ");
                        String title = sc.nextLine();
                        System.out.println(libraryService.searchByTitle(title));
                        break;

                    // ----- Borrow -----
                    case 2:
                        System.out.print("Enter Item ID (Book ISBN / CD ID / DVD ID): ");
                        String id = sc.nextLine();

                        MediaItem item = libraryService.searchById(id);

                        if (item == null) {
                            System.out.println("Item not found.");
                        } else {
                            boolean ok = borrowingService.borrowBook(current, item);
                            System.out.println("Borrow result = " + ok);
                        }
                        break;

                    // ----- Pay Fine -----
                    case 3:
                        System.out.println("Your fine = " + current.getFine().getBalance());
                        System.out.print("Amount to pay: ");
                        int amount = sc.nextInt();
                        sc.nextLine();
                        fineService.payFine(current, amount);
                        break;

                    // ----- Overdue Report -----
                    case 4:
                        borrowingService.checkOverdue(current);
                        System.out.println(borrowingService.generateOverdueReport(current));
                        System.out.println("Your current fine balance = " + current.getFine().getBalance() + " NIS");

                        break;

                    // ----- Send Reminders -----
                    case 5:
                        reminderService.sendOverdueReminders();
                        break;

                    // ----- Logout -----
                    case 6:
                        authService.logout(current.getUsername());
                        current = null;
                        System.out.println("Logged out.");
                        break;

                    // ----- Force Overdue -----
                    case 7:
                        if (current.getBorrowings().isEmpty()) {
                            System.out.println("You have no borrowings.");
                        } else {
                            for (Borrowing b : current.getBorrowings()) {
                                b.forceOverdue();
                            }
                            System.out.println("All your items marked OVERDUE for testing.");
                        }
                        break;

                    default:
                        System.out.println("Invalid option.");
                }
            }
        }

        sc.close();
    }
}
