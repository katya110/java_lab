import java.util.List;
import java.util.Map;
import java.util.Set;

public class HubReport {
    private final Set<String> uniqueStudents;
    private final Map<String, Double> completionRateByCourse;
    private final List<String> top3Courses;
    private final Map<String, Long> distributionByLevel;
    private final List<String> anomalies;

    public HubReport(Set<String> uniqueStudents,
                     Map<String, Double> completionRateByCourse,
                     List<String> top3Courses,
                     Map<String, Long> distributionByLevel,
                     List<String> anomalies) {
        this.uniqueStudents = Set.copyOf(uniqueStudents);
        this.completionRateByCourse = Map.copyOf(completionRateByCourse);
        this.top3Courses = List.copyOf(top3Courses);
        this.distributionByLevel = Map.copyOf(distributionByLevel);
        this.anomalies = List.copyOf(anomalies);
    }

    public void print() {
        System.out.println("уникальных студентов: " + uniqueStudents.size());
        System.out.println("список уникальных студентов: " + uniqueStudents);

        System.out.println("\nраспределение событий по уровням:");
        distributionByLevel.forEach((level, count) ->
                System.out.println("  - " + level + ": " + count));

        System.out.println("\nтоп-3 курса по числу записей (с детерминированным tie-breaker):");
        for (int i = 0; i < top3Courses.size(); i++) {
            String code = top3Courses.get(i);
            double rate = completionRateByCourse.getOrDefault(code, 0.0) * 100.0;
            System.out.printf("  %d. %s (доходимость: %.1f%%)%n", i + 1, code, rate);
        }

        System.out.println("\nдоходимость по всем валидным курсам:");
        completionRateByCourse.forEach((code, rate) ->
                System.out.printf("  - %s: %.1f%%%n", code, rate * 100.0));

        System.out.println("\nзафиксированные аномалии:");
        if (anomalies.isEmpty()) {
            System.out.println("  - отсутствуют");
        } else {
            anomalies.forEach(a -> System.out.println("  - " + a));
        }
    }
}
