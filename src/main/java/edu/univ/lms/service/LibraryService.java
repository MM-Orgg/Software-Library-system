package edu.univ.lms.service;

import edu.univ.lms.domain.Book;
import java.util.List;

/** US1.3 add / US1.4 search */
public interface LibraryService {
  void addBook(Book book);
  List<Book> search(String query);
}
