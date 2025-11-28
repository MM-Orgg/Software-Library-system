package edu.univ.lms.service;

import edu.univ.lms.domain.Book;
import edu.univ.lms.domain.Borrowing;
import edu.univ.lms.domain.User;
import edu.univ.lms.repository.BorrowingRepository; //i didnt create the repository yet 

public class BorrowingService {

    private final BorrowingRepository repo;

    public BorrowingService(BorrowingRepository repo){
        this.repo= repo;
    }

    public boolean borrowBook(User user, Book book){
        if (!book.isAvailable()) {
            System.out.println("Book is not available.");
            return false;
        }

        if (user.getFine().getBalance() > 0) {
            System.out.println("You cannot borrow while you have unpaid fines.");
            return false;
        }
        for (Borrowing br:user.getBorrowings()){
            if (br.isOverdue()) {
                System.out.println("You cannot borrow while you have overdue books.");
                return false;
            }
        }
        Borrowing b = new Borrowing(user, book);
        user.getBorrowings().add(b);
        repo.add(b);
        book.setAvailable(false);
        return true;
    }
    public void checkOverdue(User user) {
        for (Borrowing b : user.getBorrowings()) {
            if (b.isOverdue()){
                int days = b.overdueDays();
                int fine = days*10; 
                user.getFine().add(fine);
            }
        }
    }
}
