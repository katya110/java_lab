import java.util.List;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("Иван", 17, Set.of("Основы ООП"));
        Student s2 = new Student("Анна", 20, Set.of("Базовый Java"));
        Student s3 = new Student("Олег", 22, Set.of("Python"));
        Course course = new Course("Продвинутый Java", 19, 20, "Базовый Java");

        Rule ageRule = new AgeRule(18);
        Rule prereqRule = new PrerequisiteRule();
        Rule capacityRule = new CapacityRule();
        
        Rule rootRule = new AllOfRule(List.of(
            capacityRule,
            new AnyOfRule(List.of(prereqRule, ageRule))
        ));

        CourseHubEngine engine = new CourseHubEngine(rootRule);

        engine.processEnrollment(s1, course);
        engine.processEnrollment(s2, course);
        engine.processEnrollment(s3, course);
    }
}
