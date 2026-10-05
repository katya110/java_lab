public class EnrollmentService {
    public void enroll(Student student, Course course) throws EnrollmentRejectedException {
        try {
            validateStudent(student);
            validateCourse(course);
            checkCapacity(course);
        } catch (IllegalArgumentException e) {
            String sId = (student != null) ? student.getId() : "unknown";
            String cId = (course != null) ? course.getId() : "unknown";
            throw new EnrollmentRejectedException(sId, cId, "INVALID_INPUT", e);
        } catch (IllegalStateException e) {
            String sId = (student != null) ? student.getId() : "unknown";
            String cId = (course != null) ? course.getId() : "unknown";
            throw new EnrollmentRejectedException(sId, cId, "CAPACITY_FULL", e);
        }
    }

    private void validateStudent(Student student) {
        if (student == null || student.getId() == null) {
            throw new IllegalArgumentException("неверный студент");
        }
    }

    private void validateCourse(Course course) {
        if (course == null || course.getId() == null) {
            throw new IllegalArgumentException("неверный курс");
        }
    }

    private void checkCapacity(Course course) {
        if (course.getCapacity() <= 0) {
            throw new IllegalStateException("нет мест");
        }
    }
}
