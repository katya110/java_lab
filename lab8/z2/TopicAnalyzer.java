import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class TopicAnalyzer {

    private String normalize(String topic) {
        return topic.strip().toLowerCase();
    }

    public List<String> extractUniqueTopics(List<Course> courses) {
        return courses.stream()
                .flatMap(course -> course.getModules().stream())
                .flatMap(module -> module.getTopics().stream())
                .map(this::normalize)
                .distinct()
                .collect(Collectors.toList());
    }

    public Map<String, List<String>> buildReverseIndex(List<Course> courses) {
        return courses.stream()
                .flatMap(course -> course.getModules().stream()
                        .flatMap(module -> module.getTopics().stream())
                        .map(topic -> new TopicCourseLink(normalize(topic), course.getName())))
                .collect(Collectors.groupingBy(
                        TopicCourseLink::getTopic,
                        Collectors.mapping(TopicCourseLink::getCourseName, Collectors.toList())
                ));
    }
}
