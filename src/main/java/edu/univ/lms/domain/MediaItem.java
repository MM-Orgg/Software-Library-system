package edu.univ.lms.domain;

/**
 * Abstract base class for all media items in the library system.
 * <p>
 * A {@code MediaItem} represents any borrowable item such as:
 * <ul>
 *     <li>{@link Book}</li>
 *     <li>{@link CD}</li>
 *     <li>{@link DVD}</li>
 * </ul>
 * Each item has a unique ID, availability state, and must provide a title
 * and creator (author, artist, or director depending on type).
 * </p>
 *
 * @author Mohammad
 * @version 1.0
 */
public abstract class MediaItem {

    /** Unique identifier (ISBN for books, ID for CDs/DVDs). */
    private final String id;

    /** Indicates whether the item is available for borrowing. */
    private boolean available = true;

    /**
     * Creates a new media item with the given unique ID.
     *
     * @param id the unique identifier of the media item
     */
    protected  MediaItem(String id) {
        this.id = id;
    }

    /**
     * Returns the unique identifier of the item.
     *
     * @return the ID of the item
     */
    public String getId() {
        return id;
    }

    /**
     * Returns whether the item is currently available for borrowing.
     *
     * @return {@code true} if available, otherwise {@code false}
     */
    public boolean isAvailable() {
        return available;
    }

    /**
     * Updates the availability status of the item.
     *
     * @param available the new availability state
     */
    public void setAvailable(boolean available) {
        this.available = available;
    }

    /**
     * Returns the title of the media item.
     *
     * @return item title
     */
    public abstract String getTitle();

    /**
     * Returns the creator of the media item (author, artist, or director).
     *
     * @return item creator
     */
    public abstract String getCreator();
}
