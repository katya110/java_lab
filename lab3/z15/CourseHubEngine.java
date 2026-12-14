public class CourseHubEngine {
    private final Rule rootRule;

    public CourseHubEngine(Rule rootRule) {
        this.rootRule = rootRule;
    }

    public void processEnrollment(Student student, Course course) {
        RuleResult result = rootRule.evaluate(student, course);
        
        switch (result) {
            case Approved a -> System.out.println("ЗАЧИСЛЕН: " + student.name() + " на " + course.id());
            case Denied d -> System.out.println("ОТКАЗ: " + student.name() + " -> " + d.reason());
        }
    }
}
