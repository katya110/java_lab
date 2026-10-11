import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class InvertedIndex {
    private Map<Tag, Set<String>> index = new HashMap<>();

    public void addCourse(String courseId, Set<Tag> tags) {
        for (Tag tag : tags) {
            index.computeIfAbsent(tag, k -> new HashSet<>()).add(courseId);
        }
    }

    public void removeCourse(String courseId) {
        for (Set<String> courseIds : index.values()) {
            courseIds.remove(courseId);
        }
        index.entrySet().removeIf(entry -> entry.getValue().isEmpty());
    }

    public Set<String> findByTags(Set<Tag> tags) {
        if (tags.isEmpty()) {
            return new HashSet<>();
        }
        Set<String> result = null;
        for (Tag tag : tags) {
            Set<String> courseIds = index.get(tag);
            if (courseIds == null) {
                return new HashSet<>();
            }
            if (result == null) {
                result = new HashSet<>(courseIds);
            } else {
                result.retainAll(courseIds);
            }
        }
        return result == null ? new HashSet<>() : result;
    }

    public void print() {
        System.out.println("Индекс:");
        for (Map.Entry<Tag, Set<String>> entry : index.entrySet()) {
            System.out.println("  " + entry.getKey() + " -> " + entry.getValue());
        }
    }
}
