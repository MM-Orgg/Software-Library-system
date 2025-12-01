package edu.univ.lms.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CDTest {

    @Test
    void testCDFields() {
        CD cd = new CD("CD1", "Hits", "Artist");

        assertEquals("CD1", cd.getId());
        assertEquals("Hits", cd.getTitle());
        assertEquals("Artist", cd.getCreator());
    }

    @Test
    void testToStringFormat() {
        CD cd = new CD("CD1", "Hits", "Artist");
        String s = cd.toString();
        assertTrue(s.contains("CD1"));
        assertTrue(s.contains("Hits"));
        assertTrue(s.contains("Artist"));
    }
}
