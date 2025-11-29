package edu.univ.lms.service;

import edu.univ.lms.domain.Book;
import java.util.List;

/**
 * Provides basic library operations such as adding books
 * and searching by different criteria.
 */
public interface LibraryService {

  /**
   * Registers a new book in the library system.
   *
   * @param book the book to add
   */
  void addBook(Book book);

  /**
   * Searches for books that contain the given title.
   *
   * @param title title query
   * @return list of matching books
   */
  List<Book> searchByTitle(String title);

  /**
   * Searches for books by a specific author.
   *
   * @param author author name
   * @return list of books written by the author
   */
  List<Book> searchByAuthor(String author);

  /**
   * Looks up a book by its ISBN.
   *
   * @param isbn unique identifier
   * @return the matching book or null if not found
   */
  Book searchByIsbn(String isbn);
}
