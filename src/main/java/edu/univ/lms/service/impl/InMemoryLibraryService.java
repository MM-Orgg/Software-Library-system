package edu.univ.lms.service.impl;

import edu.univ.lms.domain.MediaItem;
import edu.univ.lms.service.LibraryService;

import java.util.ArrayList;
import java.util.List;

/**
 * In-memory implementation for storing and searching media items.
 * Supports Books, CDs, DVDs, and any MediaItem type.
 */
public class InMemoryLibraryService implements LibraryService {

  private final List<MediaItem> items = new ArrayList<>();

  /**
   * Adds any media item (Book, CD, DVD...) to the library.
   */
  @Override
  public void addItem(MediaItem item) {
    items.add(item);
    System.out.println("Item added successfully.");
  }

  /**
   * Search by title (partial match).
   */
  @Override
  public List<MediaItem> searchByTitle(String title) {
    List<MediaItem> result = new ArrayList<>();
    for (MediaItem m : items) {
      if (m.getTitle().toLowerCase().contains(title.toLowerCase())) {
        result.add(m);
      }
    }
    return result;
  }

  /**
   * Search by unique ID (ISBN, CD ID, DVD ID, etc.)
   */
  @Override
  public MediaItem searchById(String id) {
    for (MediaItem m : items) {
      if (m.getId().equalsIgnoreCase(id)) {
        return m;
      }
    }
    return null;
  }
}
