package edu.univ.lms.service.impl;

import edu.univ.lms.domain.Book;
import edu.univ.lms.domain.CD;
import edu.univ.lms.domain.MediaItem;
import edu.univ.lms.service.LibraryService;
import org.junit.jupiter.api.*;

import java.util.List;

class InMemoryLibraryServiceTest {

    @Test
    void testAddAndFindById() {
        LibraryService svc = new InMemoryLibraryService();

        MediaItem b = new Book("1", "Clean Code", "Martin");
        svc.addItem(b);

        Assertions.assertEquals(b, svc.searchById("1"));
        Assertions.assertNull(svc.searchById("XYZ"));
    }

    @Test
    void testSearchByTitle() {
        LibraryService svc = new InMemoryLibraryService();

        svc.addItem(new Book("1", "Clean Code", "Martin"));
        svc.addItem(new CD("2", "Top Hits", "Artist"));

        List<MediaItem> result = svc.searchByTitle("clean");

        Assertions.assertEquals(1, result.size());
    }
}
