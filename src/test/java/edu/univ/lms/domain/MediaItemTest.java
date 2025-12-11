package edu.univ.lms.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MediaItemTest {

    // --- Fake class to test abstract MediaItem ---
    static class FakeMediaItem extends MediaItem {

        private final String title;
        private final String creator;

        public FakeMediaItem(String id, String title, String creator) {
            super(id);
            this.title = title;
            this.creator = creator;
        }

        @Override
        public String getTitle() {
            return title;
        }

        @Override
        public String getCreator() {
            return creator;
        }
    }

    @Test
    void testConstructorAndGetters() {
        FakeMediaItem item = new FakeMediaItem("123", "Test Title", "Test Creator");

        assertEquals("123", item.getId());
        assertEquals("Test Title", item.getTitle());
        assertEquals("Test Creator", item.getCreator());
    }

    @Test
    void testInitialAvailabilityIsTrue() {
        FakeMediaItem item = new FakeMediaItem("456", "A", "B");

        assertTrue(item.isAvailable());
    }

    @Test
    void testSetAvailableFalse() {
        FakeMediaItem item = new FakeMediaItem("789", "A", "B");

        item.setAvailable(false);

        assertFalse(item.isAvailable());
    }

    @Test
    void testSetAvailableTrue() {
        FakeMediaItem item = new FakeMediaItem("111", "A", "B");

        item.setAvailable(false);
        assertFalse(item.isAvailable());

        item.setAvailable(true);
        assertTrue(item.isAvailable());
    }
}
