public class CapacityPolicy implements EnrollmentPolicy {
    @Override
    public boolean check(Student student, Course course) {
        return course.getEnrolled() < course.getCapacity();
    }
}