import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class CourseSorter {
    
    public List<Course> sortDeterministically(List<Course> courses) {
        return courses.stream()
                .sorted(Comparator.comparing(Course::getLevel)
                        .thenComparing(Course::getDuration)
                        .thenComparing(Course::getCode))
                .collect(Collectors.toList());
    }
}
