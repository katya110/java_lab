public class AgeRule implements EnrollmentRule {
    private final int minAge;

    public AgeRule(int minAge) {
        this.minAge = minAge;
    }

    @Override
    public EnrollmentResult check(Student student, Course course) {
        if (student.getAge() >= minAge) {
            return new Accepted("возраст подходит");
        }
        return new Rejected("возраст меньше " + minAge);
    }
}