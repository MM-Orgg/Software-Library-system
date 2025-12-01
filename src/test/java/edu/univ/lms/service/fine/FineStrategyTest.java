package edu.univ.lms.service.fine;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FineStrategyTest {

    @Test
    void testBookFineStrategy() {
        BookFineStrategy strategy = new BookFineStrategy();
        Assertions.assertEquals(0, strategy.calculateFine(0));
        Assertions.assertEquals(10, strategy.calculateFine(1));
        Assertions.assertEquals(50, strategy.calculateFine(5));
    }

    @Test
    void testCDFineStrategy() {
        CDFineStrategy strategy = new CDFineStrategy();
        Assertions.assertEquals(0, strategy.calculateFine(0));
        Assertions.assertEquals(20, strategy.calculateFine(1));
        Assertions.assertEquals(100, strategy.calculateFine(5));
    }

    @Test
    void testDVDFineStrategy() {
        DVDFineStrategy strategy = new DVDFineStrategy();
        Assertions.assertEquals(0, strategy.calculateFine(0));
        Assertions.assertEquals(3, strategy.calculateFine(1));
        Assertions.assertEquals(15, strategy.calculateFine(5));
    }
}
