package edu.univ.lms.service.impl;

import edu.univ.lms.domain.Book;
import edu.univ.lms.service.LibraryService;
import java.util.*;
import java.util.stream.Collectors;

public class InMemoryLibraryService implements LibraryService {
  private final Map<String,Book> byIsbn = new HashMap<>();

  @Override public void addBook(Book b) {
    if (byIsbn.containsKey(b.getIsbn())) throw new IllegalArgumentException("ISBN exists");
    byIsbn.put(b.getIsbn(), b);
  }

  @Override public List<Book> search(String q) {
    String s = q.toLowerCase(Locale.ROOT);
    return byIsbn.values().stream().filter(b ->
      b.getIsbn().toLowerCase().contains(s) ||
      b.getTitle().toLowerCase().contains(s) ||
      b.getAuthor().toLowerCase().contains(s)
    ).collect(Collectors.toList());
  }
}