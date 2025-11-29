package edu.univ.lms.domain;

/**
 * Represents a Book in the library.
 * A Book is a type of {@link MediaItem} identified by its ISBN.
 * <p>
 * Each Book contains:
 * <ul>
 *   <li>Title</li>
 *   <li>Author</li>
 *   <li>ISBN (inherited as MediaItem id)</li>
 * </ul>
 *
 * Fine rule:
 * <p>Books apply {@code BookFineStrategy} = 10 NIS per overdue day.</p>
 *
 * @author Mohammad
 * @version 1.0
 */
public class Book extends MediaItem {

  /** Title of the book. */
  private final String title;

  /** Author (creator) of the book. */
  private final String author;

  /**
   * Creates a new Book.
   *
   * @param isbn   unique identifier for the book
   * @param title  title of the book
   * @param author author of the book
   */
  public Book(String isbn, String title, String author) {
    super(isbn);
    this.title = title;
    this.author = author;
  }

  /**
   * Gets the title of this Book.
   *
   * @return title of the book
   */
  @Override
  public String getTitle() {
    return title;
  }

  /**
   * Gets the creator (author) of this Book.
   *
   * @return author name
   */
  @Override
  public String getCreator() {
    return author;
  }

  /**
   * Returns the book's ISBN.
   *
   * @return ISBN string
   */
  public String getIsbn() {
    return getId();
  }

  /**
   * Returns a readable string describing the book.
   *
   * @return formatted Book information
   */
  @Override
  public String toString() {
    return "Book{isbn='" + getId() +
            "', title='" + title +
            "', author='" + author +
            "', available=" + isAvailable() +
            "}";
  }
}
