package edu.univ.lms.service;

import edu.univ.lms.domain.MediaItem;
import java.util.List;

/**
 * Provides library operations for all media types
 * (Books, CDs, DVDs...) using polymorphism.
 */
public interface LibraryService {

  /**
   * Adds any media item (Book, CD, DVD...) to the library.
   *
   * @param item media item to add
   */
  void addItem(MediaItem item);

  /**
   * Searches for media items whose title contains the given keyword.
   *
   * @param title search keyword
   * @return list of matching items
   */
  List<MediaItem> searchByTitle(String title);

  /**
   * Searches for a media item by its unique ID (ISBN, CD ID, DVD ID…).
   *
   * @param id unique identifier
   * @return matching item or null if not found
   */
  MediaItem searchById(String id);
}
