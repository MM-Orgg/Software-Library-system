package edu.univ.lms;

import edu.univ.lms.domain.Book;
import edu.univ.lms.repository.BookRepository;
import edu.univ.lms.service.LibraryService;
import edu.univ.lms.service.impl.InMemoryLibraryService;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class LibraryServiceTest {

  @Test
  void testAddAndSearchBook() {
    BookRepository repo = new BookRepository();
    LibraryService svc = new InMemoryLibraryService(repo);

    Book b = new Book("111", "Clean Code", "Robert Martin");
    svc.addBook(b);

    List<Book> result = svc.searchByTitle("Clean Code");

    assertEquals(1, result.size());
    assertEquals("Clean Code", result.get(0).getTitle());
  }

  @Test
  void testSearchNotFound() {
    BookRepository repo = new BookRepository();
    LibraryService svc = new InMemoryLibraryService(repo);

    List<Book> result = svc.searchByTitle("Nothing");

    assertTrue(result.isEmpty());
  }
}
