import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Map<String, Course> index = new HashMap<>();

        index.put("CS101", new Course("CS101", "Java"));
        index.put("CS102", new Course("CS102", "Python"));
        index.put("CS103", new Course("CS103", "C++"));

        try {
            addCourse(index, "CS101", new Course("CS101", "Java Advanced"));
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        System.out.println("get CS102: " + index.get("CS102"));
        System.out.println("get CS999: " + index.get("CS999"));
        System.out.println("containsKey CS103: " + index.containsKey("CS103"));
        System.out.println("containsKey CS999: " + index.containsKey("CS999"));

        index.putIfAbsent("CS104", new Course("CS104", "Go"));
        index.putIfAbsent("CS101", new Course("CS101", "Override"));
        System.out.println("После putIfAbsent: " + index);

        index.computeIfAbsent("CS105", k -> new Course(k, "Rust"));
        index.computeIfAbsent("CS101", k -> new Course(k, "Override"));
        System.out.println("После computeIfAbsent: " + index);
    }

    static void addCourse(Map<String, Course> index, String id, Course course) {
        if (index.containsKey(id)) {
            throw new IllegalArgumentException("ID " + id + " уже занят");
        }
        index.put(id, course);
    }
}
