import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ReportGenerator {
    private final int maxAnomalies;

    public ReportGenerator(int maxAnomalies) {
        this.maxAnomalies = maxAnomalies;
    }

    public HubReport generate(Stream<EnrollmentEvent> events) {
        Set<String> uniqueStudents = new TreeSet<>();
        Map<String, CourseCompletionMetrics> metricsByCourse = new HashMap<>();
        Map<String, Long> countByLevel = new TreeMap<>();
        List<String> anomalies = new ArrayList<>();

        events.forEach(event -> {
            if (event == null || event.getStudentId() == null || event.getStudentId().isBlank()) {
                recordAnomaly(anomalies, "пустой идентификатор студента в событии: " + event);
                return;
            }
            if (event.getCourseCode() == null || event.getCourseCode().isBlank()) {
                recordAnomaly(anomalies, "отсутствует код курса у студента " + event.getStudentId());
                return;
            }
            if (event.getLevel() == null || event.getLevel().isBlank()) {
                recordAnomaly(anomalies, "не указан уровень у курса " + event.getCourseCode());
                return;
            }

            uniqueStudents.add(event.getStudentId().strip());
            metricsByCourse
                    .computeIfAbsent(event.getCourseCode().strip(), k -> new CourseCompletionMetrics())
                    .record(event.isCompleted());
            countByLevel.merge(event.getLevel().strip().toLowerCase(), 1L, Long::sum);
        });

        Map<String, Double> completionRates = metricsByCourse.entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        e -> e.getValue().getCompletionRate(),
                        (a, b) -> a,
                        TreeMap::new
                ));

        List<String> top3 = metricsByCourse.entrySet().stream()
                .sorted(this::compareCourseEntries)
                .limit(3)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());

        return new HubReport(uniqueStudents, completionRates, top3, countByLevel, anomalies);
    }

    private int compareCourseEntries(Map.Entry<String, CourseCompletionMetrics> first,
                                     Map.Entry<String, CourseCompletionMetrics> second) {
        int byEnrollments = Integer.compare(
                second.getValue().getEnrollments(),
                first.getValue().getEnrollments()
        );
        return byEnrollments != 0 ? byEnrollments : first.getKey().compareTo(second.getKey());
    }

    private void recordAnomaly(List<String> anomalies, String message) {
        if (anomalies.size() < maxAnomalies) {
            anomalies.add(message);
        }
    }
}
