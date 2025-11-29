package edu.univ.lms.repository;

import edu.univ.lms.domain.Book;
import java.util.ArrayList;
import java.util.List;

/**
 * A simple in-memory repository for storing and searching books.
 * Provides lookup methods by ISBN, title, and author.
 */
public class BookRepository {

    private final List<Book> books = new ArrayList<>();

    /**
     * Adds a new book to the repository.
     *
     * @param book the book to add
     */
    public void add(Book book) {
        books.add(book);
    }

    /**
     * @return all stored books
     */
    public List<Book> findAll() {
        return books;
    }

    /**
     * Finds a book using its ISBN.
     *
     * @param isbn the ISBN to search for
     * @return the matching book, or null if not found
     */
    public Book findByIsbn(String isbn) {
        for (Book b : books) {
            if (b.getIsbn().equalsIgnoreCase(isbn)) {
                return b;
            }
        }
        return null;
    }

    /**
     * Searches for books whose title contains the given text.
     *
     * @param title text to match in the title
     * @return list of matching books
     */
    public List<Book> findByTitle(String title) {
        List<Book> result = new ArrayList<>();
        for (Book b : books) {
            if (b.getTitle().toLowerCase().contains(title.toLowerCase())) {
                result.add(b);
            }
        }
        return result;
    }

    /**
     * Finds books written by the given author.
     *
     * @param author the author's name
     * @return list of books by that author
     */
    public List<Book> findByAuthor(String author) {
        List<Book> result = new ArrayList<>();
        for (Book b : books) {
            if (b.getCreator().equalsIgnoreCase(author)) {
                result.add(b);
            }
        }
        return result;
    }
}
