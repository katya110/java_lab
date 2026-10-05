public class AllOfRule implements EnrollmentRule {
    private final EnrollmentRule[] rules;

    public AllOfRule(EnrollmentRule... rules) {
        this.rules = rules;
    }

    @Override
    public EnrollmentResult check(Student student, Course course) {
        for (EnrollmentRule rule : rules) {
            EnrollmentResult result = rule.check(student, course);
            if (result instanceof Rejected r) {
                return r;
            }
        }
        return new Accepted("все правила пройдены");
    }
}