import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Generic in-memory storage for one type of item.
 * It owns collection storage, not business rules.
 */
public final class MemoryStore<T> {
    private final List<T> items = new ArrayList<>();

    public void save(T item) {
        if (item == null) {
            throw new IllegalArgumentException("Stored item cannot be null");
        }
        items.add(item);
    }

    public T findByIndex(int index) {
        return items.get(index);
    }

    public List<T> findAll() {
        return Collections.unmodifiableList(items);
    }

    public int size() {
        return items.size();
    }
}
