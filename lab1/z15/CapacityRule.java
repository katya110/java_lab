public class CapacityRule implements EnrollmentRule {
    @Override
    public EnrollmentResult check(Student student, Course course) {
        if (course.getEnrolled() < course.getCapacity()) {
            return new Accepted("есть свободные места");
        }
        return new Rejected("курс переполнен");
    }
}