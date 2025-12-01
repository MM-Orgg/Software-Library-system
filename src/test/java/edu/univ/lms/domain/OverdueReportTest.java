package edu.univ.lms.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

class OverdueReportTest {

    @Test
    void testReportData() {
        User u = new User("m", "1");
        Borrowing b = new Borrowing(u, new Book("111", "Clean", "Author"));
        b.forceOverdue();

        OverdueReport r = new OverdueReport(u, List.of(b), 50);

        assertEquals(u, r.getUser());
        assertEquals(1, r.getOverdueItems().size());
        assertEquals(50, r.getTotalFine());
    }

    @Test
    void testToString() {
        User u = new User("m", "1");
        Borrowing b = new Borrowing(u, new Book("111", "Clean", "Author"));
        b.forceOverdue();

        OverdueReport r = new OverdueReport(u, List.of(b), 50);

        String s = r.toString();

        assertTrue(s.contains("m"));
        assertTrue(s.contains("Total fine"));
        assertTrue(s.contains("Clean"));
    }
}
