import java.util.*;

public class CourseRepository {
    private final Map<String, Course> courses = new HashMap<>();

    public CourseRepository() {
        courses.put("c1", new Course("c1", "Java", 5000));
        courses.put("c2", new Course("c2", "Python", 4000));
    }

    public Optional<Course> findCourse(String id) {
        return Optional.ofNullable(courses.get(id));
    }
}
