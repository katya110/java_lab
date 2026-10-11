import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InMemoryRepository<ID, T> implements Repository<ID, T> {
    private final Map<ID, T> storage = new HashMap<>();

    @Override
    public void save(ID id, T entity) {
        if (id == null || entity == null) {
            throw new IllegalArgumentException("ID и сущность не могут быть null");
        }
        storage.put(id, entity);
    }

    @Override
    public T findById(ID id) {
        if (id == null) {
            throw new IllegalArgumentException("ID не может быть null");
        }
        return storage.get(id);
    }

    @Override
    public List<T> findAll() {
        return Collections.unmodifiableList(new ArrayList<>(storage.values()));
    }

    @Override
    public void deleteById(ID id) {
        if (id == null) {
            throw new IllegalArgumentException("ID не может быть null");
        }
        storage.remove(id);
    }
}
