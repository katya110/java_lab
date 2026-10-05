public class GpaRule implements EnrollmentRule {
    private final double minGpa;

    public GpaRule(double minGpa) {
        this.minGpa = minGpa;
    }

    @Override
    public EnrollmentResult check(Student student, Course course) {
        if (student.getGpa() >= minGpa) {
            return new Accepted("средний балл достаточен");
        }
        return new Rejected("средний балл ниже " + minGpa);
    }
}