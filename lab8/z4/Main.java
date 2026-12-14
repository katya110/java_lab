import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        List<Course> courses = Arrays.asList(
            new Course("java basics", "beginner", 10),
            new Course("sql intro", "beginner", 20),
            new Course("spring boot", "advanced", 60),
            new Course("microservices", "advanced", 40)
        );

        System.out.println("исходный список курсов:");
        for (Course c : courses) {
            System.out.println("  - " + c);
        }

        CourseAnalyzer analyzer = new CourseAnalyzer();
        Map<String, LevelSummary> summary = analyzer.summarizeByLevel(courses);

        System.out.println("\nстатистика по уровням (собрана за один проход):");
        summary.forEach((level, stats) -> 
            System.out.println("  - " + level + " -> " + stats)
        );
    }
}
