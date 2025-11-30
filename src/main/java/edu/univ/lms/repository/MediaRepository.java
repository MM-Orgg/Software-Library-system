package edu.univ.lms.repository;

import edu.univ.lms.domain.MediaItem;
import java.util.ArrayList;
import java.util.List;

public class MediaRepository {

    private final List<MediaItem> items = new ArrayList<>();

    public void add(MediaItem item) {
        items.add(item);
    }

    public List<MediaItem> findByTitle(String title) {
        List<MediaItem> result = new ArrayList<>();
        for (MediaItem m : items) {
            if (m.getTitle().toLowerCase().contains(title.toLowerCase())) {
                result.add(m);
            }
        }
        return result;
    }

    public MediaItem findById(String id) {
        for (MediaItem m : items) {
            if (m.getId().equalsIgnoreCase(id)) {
                return m;
            }
        }
        return null;
    }

    public List<MediaItem> findAll() {
        return items;
    }
}
