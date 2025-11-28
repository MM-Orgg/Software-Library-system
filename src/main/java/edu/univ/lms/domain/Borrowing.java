package edu.univ.lms.domain;
import java.time.LocalDate;

public class Borrowing {

	    private final User user;
	    private final Book book;
	    private final LocalDate startDate;
	    private final LocalDate dueDate;
	    public Borrowing(User user, Book book) {
	        this.user = user;
	        this.book = book;
	        this.startDate = LocalDate.now();
	        this.dueDate = startDate.plusDays(28); 
	    }
	    public User getUser(){return user;}
	    public Book getBook(){return book;}
	    public LocalDate getStartDate(){return startDate;}
	    public LocalDate getDueDate(){return dueDate;}
	    public boolean isOverdue(){
	        return LocalDate.now().isAfter(dueDate);
	    }
	    public int overdueDays() {
	        if (!isOverdue())return 0;
	        return (int)java.time.temporal.ChronoUnit.DAYS.between(dueDate, LocalDate.now());
	    }
	

}
