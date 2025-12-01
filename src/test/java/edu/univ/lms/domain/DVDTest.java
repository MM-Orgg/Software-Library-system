package edu.univ.lms.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DVDTest {

    @Test
    void testDVDFields() {
        DVD dvd = new DVD("D1", "Movie", "Director");

        assertEquals("D1", dvd.getId());
        assertEquals("Movie", dvd.getTitle());
        assertEquals("Director", dvd.getCreator());
    }

    @Test
    void testToStringFormat() {
        DVD dvd = new DVD("D1", "Movie", "Director");

        String s = dvd.toString();
        assertTrue(s.contains("D1"));
        assertTrue(s.contains("Movie"));
        assertTrue(s.contains("Director"));
    }
}
