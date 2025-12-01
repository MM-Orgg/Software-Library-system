package edu.univ.lms.service.impl;

import edu.univ.lms.domain.User;
import edu.univ.lms.service.FineService;
import org.junit.jupiter.api.*;

class InMemoryFineServiceTest {

    @Test
    void testPayFine_Normal() {
        User u = new User("m", "1");
        u.getFine().add(50);

        FineService fs = new InMemoryFineService();
        fs.payFine(u, 20);

        Assertions.assertEquals(30, u.getFine().getBalance());
    }

    @Test
    void testPayFine_Overpay() {
        User u = new User("m", "1");
        u.getFine().add(30);

        FineService fs = new InMemoryFineService();
        fs.payFine(u, 100);

        Assertions.assertEquals(0, u.getFine().getBalance());
    }

    @Test
    void testPayFine_NoFines() {
        User u = new User("m", "1");
        FineService fs = new InMemoryFineService();
        fs.payFine(u, 10);

        Assertions.assertEquals(0, u.getFine().getBalance());
    }

    @Test
    void testPayFine_InvalidAmount() {
        User u = new User("m", "1");
        u.getFine().add(20);

        FineService fs = new InMemoryFineService();
        fs.payFine(u, -5);

        Assertions.assertEquals(20, u.getFine().getBalance());
    }
}
