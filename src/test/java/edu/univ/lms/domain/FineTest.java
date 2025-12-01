package edu.univ.lms.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FineTest {

    @Test
    void testAddFine() {
        Fine f = new Fine();
        f.add(30);
        assertEquals(30, f.getBalance());
    }

    @Test
    void testPayFine() {
        Fine f = new Fine();
        f.add(50);
        f.pay(20);
        assertEquals(30, f.getBalance());
    }

    @Test
    void testPayMoreThanBalance() {
        Fine f = new Fine();
        f.add(20);
        f.pay(999);
        assertEquals(0, f.getBalance());
    }
}
