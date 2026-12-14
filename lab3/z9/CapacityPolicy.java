public class CapacityPolicy implements EnrollmentPolicy {
    @Override
    public boolean canEnroll(Student student, Course course) {
        return course.currentStudents() < course.maxCapacity();
    }
}
