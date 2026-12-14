import java.util.List;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        List<EnrollmentEvent> sourceEvents = List.of(
                new EnrollmentEvent("u3", "java_core", "beginner", true),
                new EnrollmentEvent("u1", "java_core", "beginner", false),
                new EnrollmentEvent("u2", "spring_boot", "intermediate", true),
                new EnrollmentEvent("u4", "java_core", "beginner", true),
                new EnrollmentEvent("u1", "sql_basics", "beginner", true),
                new EnrollmentEvent("u5", "docker_ops", "advanced", false),
                new EnrollmentEvent("u2", "sql_basics", "beginner", false),
                new EnrollmentEvent("u6", "", "beginner", false),
                new EnrollmentEvent("u7", "spring_boot", "", true),
                new EnrollmentEvent("u8", "k8s_pro", "advanced", true)
        );

        System.out.println("входной поток событий (" + sourceEvents.size() + " записей):");
        for (EnrollmentEvent event : sourceEvents) {
            System.out.println("  - " + event);
        }
        System.out.println();

        ReportGenerator generator = new ReportGenerator(5);
        HubReport report = generator.generate(sourceEvents.stream());
        report.print();
    }
}
