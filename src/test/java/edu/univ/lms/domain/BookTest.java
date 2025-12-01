package edu.univ.lms.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BookTest {

    @Test
    void testBookFields() {
        Book b = new Book("111", "Clean Code", "Robert Martin");

        assertEquals("111", b.getIsbn());
        assertEquals("Clean Code", b.getTitle());
        assertEquals("Robert Martin", b.getCreator());
        assertTrue(b.isAvailable());
    }

    @Test
    void testToStringContainsData() {
        Book b = new Book("111", "Clean Code", "Robert Martin");
        String s = b.toString();

        assertTrue(s.contains("Clean Code"));
        assertTrue(s.contains("Robert Martin"));
        assertTrue(s.contains("available"));
    }
}
