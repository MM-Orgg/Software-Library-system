package edu.univ.lms.repository;

import edu.univ.lms.domain.Book;
import edu.univ.lms.domain.CD;
import edu.univ.lms.domain.MediaItem;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MediaRepositoryTest {

    @Test
    void testAddAndFindAll() {
        MediaRepository repo = new MediaRepository();
        MediaItem b = new Book("111", "Clean Code", "Martin");

        repo.add(b);

        assertEquals(1, repo.findAll().size());
        assertTrue(repo.findAll().contains(b));
    }

    @Test
    void testFindById() {
        MediaRepository repo = new MediaRepository();
        repo.add(new CD("CD1", "Hits", "Artist"));

        assertNotNull(repo.findById("cd1"));
        assertNull(repo.findById("unknown"));
    }

    @Test
    void testFindByTitle() {
        MediaRepository repo = new MediaRepository();
        repo.add(new Book("111", "Clean Code", "Martin"));
        repo.add(new CD("CD1", "Top Hits", "Artist"));

        List<MediaItem> result = repo.findByTitle("clean");

        assertEquals(1, result.size());
        assertEquals("Clean Code", result.get(0).getTitle());
    }
}
