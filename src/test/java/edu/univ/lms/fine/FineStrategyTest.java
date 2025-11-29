package edu.univ.lms.fine;

import edu.univ.lms.service.fine.BookFineStrategy;
import edu.univ.lms.service.fine.CDFineStrategy;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FineStrategyTest {

    @Test
    void testBookFineStrategy() {
        BookFineStrategy s = new BookFineStrategy();
        assertEquals(30, s.calculateFine(3));   // 3 days * 10 NIS
    }

    @Test
    void testCDFineStrategy() {
        CDFineStrategy s = new CDFineStrategy();
        assertEquals(60, s.calculateFine(3));   // 3 days * 20 NIS
    }
}
