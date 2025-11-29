package edu.univ.lms.service.impl;

import edu.univ.lms.domain.Book;
import edu.univ.lms.repository.BookRepository;
import edu.univ.lms.service.LibraryService;

import java.util.List;

/**
 * Simple in-memory implementation of library operations.
 * Provides basic book registration and search features.
 */
public class InMemoryLibraryService implements LibraryService {

  private final BookRepository bookRepo;

  /**
   * Creates an in-memory library service.
   *
   * @param bookRepo the repository used to store books
   */
  public InMemoryLibraryService(BookRepository bookRepo) {
    this.bookRepo = bookRepo;
  }

  /**
   * Adds a new book to the library.
   */
  @Override
  public void addBook(Book book) {
    bookRepo.add(book);
    System.out.println("Book added successfully.");
  }

  /**
   * Searches books by title (contains match).
   */
  @Override
  public List<Book> searchByTitle(String title) {
    return bookRepo.findByTitle(title);
  }

  /**
   * Searches books by author.
   */
  @Override
  public List<Book> searchByAuthor(String author) {
    return bookRepo.findByAuthor(author);
  }

  /**
   * Searches a book by its ISBN.
   */
  @Override
  public Book searchByIsbn(String isbn) {
    return bookRepo.findByIsbn(isbn);
  }
}
