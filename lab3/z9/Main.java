import java.util.List;

public class Main {
    public static void main(String[] args) {
        Student youngStudent = new Student("Иван", 17, List.of("Базовый Java"));
        Student olderStudent = new Student("Анна", 20, List.of());
        Course javaAdvanced = new Course("Продвинутый Java", 10, 20, "Базовый Java");

        System.out.println("Сценарий 1: Политика по возрасту (18+)");
        EnrollmentService ageService = new EnrollmentService(new AgePolicy(18));
        ageService.enroll(youngStudent, javaAdvanced);
        ageService.enroll(olderStudent, javaAdvanced);

        System.out.println();

        System.out.println("Сценарий 2: Политика по пререквизитам (требуется Базовый Java)");
        EnrollmentService prereqService = new EnrollmentService(new PrerequisitePolicy());
        prereqService.enroll(youngStudent, javaAdvanced);
        prereqService.enroll(olderStudent, javaAdvanced);
    }
}
