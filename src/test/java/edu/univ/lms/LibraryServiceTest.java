package edu.univ.lms;

import edu.univ.lms.domain.Book;
import edu.univ.lms.domain.MediaItem;
import edu.univ.lms.service.LibraryService;
import edu.univ.lms.service.impl.InMemoryLibraryService;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class LibraryServiceTest {

  @Test
  void testAddAndSearchItem() {
    LibraryService svc = new InMemoryLibraryService();

    svc.addItem(new Book("111", "Clean Code", "Robert Martin"));

    List<MediaItem> found = svc.searchByTitle("Clean");

    assertEquals(1, found.size());
    assertEquals("Clean Code", found.get(0).getTitle());
  }

  @Test
  void testSearchById() {
    LibraryService svc = new InMemoryLibraryService();

    svc.addItem(new Book("222", "Effective Java", "Joshua Bloch"));

    MediaItem item = svc.searchById("222");

    assertNotNull(item);
    assertEquals("Effective Java", item.getTitle());
  }
}
