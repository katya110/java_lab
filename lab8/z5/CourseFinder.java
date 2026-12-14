import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class CourseFinder {

    public Optional<Course> findLongest(List<Course> courses) {
        return courses.stream()
                .max(Comparator.comparingInt(Course::getDuration));
    }

    public String getLongestCourseNameOrDefault(List<Course> courses, String fallbackName) {
        return findLongest(courses)
                .map(Course::getName)
                .orElse(fallbackName);
    }
}
