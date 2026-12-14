import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Module m1 = new Module(Arrays.asList(" java core ", " collections"));
        Module m2 = new Module(Arrays.asList("SQL ", " JDBC "));
        Course c1 = new Course("backend", Arrays.asList(m1, m2));

        Module m3 = new Module(Arrays.asList("Spring ", " java core"));
        Course c2 = new Course("frameworks", Arrays.asList(m3));

        List<Course> courses = Arrays.asList(c1, c2);
        TopicAnalyzer analyzer = new TopicAnalyzer();

        System.out.println("уникальные нормализованные темы:");
        for (String topic : analyzer.extractUniqueTopics(courses)) {
            System.out.println("  - " + topic);
        }

        System.out.println("\nобратный индекс (тема -> курсы):");
        Map<String, List<String>> index = analyzer.buildReverseIndex(courses);
        index.forEach((topic, courseList) -> 
            System.out.println("  - " + topic + ": " + courseList)
        );
    }
}
