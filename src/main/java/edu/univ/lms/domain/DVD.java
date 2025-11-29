package edu.univ.lms.domain;

/**
 * Represents a DVD media item in the library system.
 * <p>
 * DVDs can have their own borrowing and fine rules using {@link edu.univ.lms.service.fine.FineStrategy}.
 * The system supports polymorphic media handling, so DVDs behave the same as Books and CDs
 * when borrowed, but may apply different overdue rules in advanced extensions.
 * </p>
 *
 * Fields include:
 * <ul>
 *     <li>Title of the DVD</li>
 *     <li>Director / creator</li>
 * </ul>
 *
 * @author Mohammad
 * @version 1.0
 */
public class DVD extends MediaItem {

    /** The title of the DVD. */
    private final String title;

    /** The director or creator of the DVD. */
    private final String director;

    /**
     * Constructs a new DVD media item.
     *
     * @param id        unique identifier for the DVD
     * @param title     title of the movie / video
     * @param director  director or main creator
     */
    public DVD(String id, String title, String director) {
        super(id);
        this.title = title;
        this.director = director;
    }

    /** @return the DVD title */
    @Override
    public String getTitle() {
        return title;
    }

    /** @return the DVD director */
    @Override
    public String getCreator() {
        return director;
    }

    @Override
    public String toString() {
        return "DVD{id='" + getId() + "', title='" + title +
                "', director='" + director +
                "', available=" + isAvailable() + "}";
    }
}
