package edu.univ.lms.repository;

import edu.univ.lms.domain.Book;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BookRepositoryTest {

    @Test
    void testAddAndFindAll() {
        BookRepository repo = new BookRepository();
        Book b1 = new Book("111", "Clean Code", "Martin");

        repo.add(b1);

        assertEquals(1, repo.findAll().size());
        assertTrue(repo.findAll().contains(b1));
    }

    @Test
    void testFindByIsbn() {
        BookRepository repo = new BookRepository();
        repo.add(new Book("111", "Clean Code", "Martin"));

        assertNotNull(repo.findByIsbn("111"));
        assertNull(repo.findByIsbn("999"));
    }

    @Test
    void testFindByTitle() {
        BookRepository repo = new BookRepository();
        repo.add(new Book("111", "Clean Code", "Martin"));
        repo.add(new Book("222", "Java Concurrency", "Goetz"));

        List<Book> result = repo.findByTitle("clean");

        assertEquals(1, result.size());
        assertEquals("Clean Code", result.get(0).getTitle());
    }

    @Test
    void testFindByAuthor() {
        BookRepository repo = new BookRepository();
        repo.add(new Book("111", "Clean Code", "Martin"));
        repo.add(new Book("222", "Effective Java", "Bloch"));

        List<Book> martinBooks = repo.findByAuthor("martin");

        assertEquals(1, martinBooks.size());
        assertEquals("Martin", martinBooks.get(0).getCreator());
    }
}
