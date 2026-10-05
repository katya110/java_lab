public class EnrollmentService {
    private final EnrollmentRule rule;

    public EnrollmentService(EnrollmentRule rule) {
        this.rule = rule;
    }

    public void enroll(Student student, Course course) {
        EnrollmentResult result = rule.check(student, course);
        String summary = switch (result) {
            case Accepted a -> student.getName() + " → " + course.getTitle() + ": зачислен (" + a.message() + ")";
            case Rejected r -> student.getName() + " → " + course.getTitle() + ": отказано (" + r.reason() + ")";
            case Partial p -> student.getName() + " → " + course.getTitle() + ": условно (" + p.note() + ")";
        };
        System.out.println(summary);
    }
}