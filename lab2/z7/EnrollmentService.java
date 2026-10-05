public class EnrollmentService {
    public void enroll(String studentId, Course course) throws EnrollmentRejectedException {
        if (studentId == null || studentId.isEmpty()) {
            throw new EnrollmentRejectedException("пустой id студента");
        }
        if (course.getPrice() <= 0) {
            throw new EnrollmentRejectedException("курс недоступен");
        }
    }
}
