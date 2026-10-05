public class EnrollmentValidator {
    public void validate(String studentId, String courseId, int age) {
        if (studentId == null || studentId.isBlank()) {
            throw new IllegalArgumentException("studentId");
        }
        if (courseId == null || courseId.isBlank()) {
            throw new IllegalArgumentException("courseId");
        }
        if (age < 16) {
            throw new IllegalArgumentException("age");
        }
        if (age > 99) {
            throw new IllegalArgumentException("age");
        }
    }
}
