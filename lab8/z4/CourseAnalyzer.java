import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CourseAnalyzer {

    public Map<String, LevelSummary> summarizeByLevel(List<Course> courses) {
        return courses.stream()
                .collect(Collectors.groupingBy(
                        Course::getLevel,
                        Collectors.collectingAndThen(
                                Collectors.summarizingInt(Course::getDuration),
                                stats -> new LevelSummary(stats.getCount(), stats.getAverage())
                        )
                ));
    }
}
