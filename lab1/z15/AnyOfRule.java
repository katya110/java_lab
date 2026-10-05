public class AnyOfRule implements EnrollmentRule {
    private final EnrollmentRule[] rules;

    public AnyOfRule(EnrollmentRule... rules) {
        this.rules = rules;
    }

    @Override
    public EnrollmentResult check(Student student, Course course) {
        for (EnrollmentRule rule : rules) {
            EnrollmentResult result = rule.check(student, course);
            if (result instanceof Accepted) {
                return new Accepted("хотя бы одно правило пройдено");
            }
        }
        return new Rejected("ни одно правило не пройдено");
    }
}