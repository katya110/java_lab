public class EnrollmentService {

    public EnrollmentResult enroll(Student student, Course course) {
        if (course.getStatus() != Course.Status.OPEN) {
            return EnrollmentResult.REJECTED_STATUS;
        }
        if (course.getEnrolled() >= course.getCapacity()) {
            return EnrollmentResult.REJECTED_CAPACITY;
        }
        if (student.getCompletedCourses() < course.getRequiredPrereq()) {
            return EnrollmentResult.REJECTED_PREREQ;
        }
        if (student.getPreviousAttempts() >= 1) {
            return EnrollmentResult.REJECTED_REPEAT;
        }
        return EnrollmentResult.ACCEPTED;
    }
}
