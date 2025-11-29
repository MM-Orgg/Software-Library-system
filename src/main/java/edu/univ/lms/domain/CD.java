package edu.univ.lms.domain;

/**
 * Represents a CD media item in the library.
 * <p>
 * CDs follow Sprint-5 rules:
 * <ul>
 *     <li>Borrowing period: <b>7 days</b></li>
 *     <li>Fine strategy: {@code CDFineStrategy} → <b>20 NIS per overdue day</b></li>
 * </ul>
 *
 * This class extends {@link MediaItem} and adds CD-specific metadata
 * such as the title and the artist.
 *
 * @author Mohammad
 * @version 1.0
 */
public class CD extends MediaItem {

    /** Title of the CD. */
    private final String title;

    /** Artist or creator of the CD. */
    private final String artist;

    /**
     * Creates a new CD media item.
     *
     * @param id     unique identifier (e.g., "CD-1")
     * @param title  CD title
     * @param artist creator/artist
     */
    public CD(String id, String title, String artist) {
        super(id);
        this.title = title;
        this.artist = artist;
    }

    /** @return the CD title */
    @Override
    public String getTitle() {
        return title;
    }

    /** @return the artist or creator */
    @Override
    public String getCreator() {
        return artist;
    }

    @Override
    public String toString() {
        return "CD{id='" + getId() + "', title='" + title +
                "', artist='" + artist +
                "', available=" + isAvailable() + "}";
    }
}
