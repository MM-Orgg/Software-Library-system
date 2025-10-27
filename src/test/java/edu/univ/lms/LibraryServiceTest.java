package edu.univ.lms;

import edu.univ.lms.domain.Book;
import edu.univ.lms.service.LibraryService;
import edu.univ.lms.service.impl.InMemoryLibraryService;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LibraryServiceTest {
  @Test void add_and_search_book() {
    LibraryService svc = new InMemoryLibraryService();
    svc.addBook(new Book("978-0-12","Clean Code","Robert Martin"));
    assertEquals(1, svc.search("Clean").size());
    assertEquals(1, svc.search("978-0-12").size());
  }
}