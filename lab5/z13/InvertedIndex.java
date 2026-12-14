import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class InvertedIndex<T, C> {
    private final Map<T, Set<C>> index = new HashMap<>();

    public void add(C courseId, Set<T> tags) {
        for (T tag : tags) {
            index.computeIfAbsent(tag, k -> new HashSet<>()).add(courseId);
        }
    }

    public void remove(C courseId, Set<T> tags) {
        for (T tag : tags) {
            Set<C> courses = index.get(tag);
            if (courses != null) {
                courses.remove(courseId);
                if (courses.isEmpty()) {
                    index.remove(tag);
                }
            }
        }
    }

    public Set<C> intersect(Set<T> tags) {
        if (tags == null || tags.isEmpty()) {
            return new HashSet<>();
        }
        
        Set<C> result = null;
        for (T tag : tags) {
            Set<C> courses = index.get(tag);
            if (courses == null) {
                return new HashSet<>();
            }
            if (result == null) {
                result = new HashSet<>(courses);
            } else {
                result.retainAll(courses);
            }
        }
        return result != null ? result : new HashSet<>();
    }

    public void printIndex() {
        System.out.println("Текущий индекс: " + index);
    }
}
