public class EnrollmentRejectedException extends RuntimeException {
    private final String studentId;
    private final String courseId;
    private final String reasonCode;

    public EnrollmentRejectedException(String studentId, String courseId, String reasonCode, Throwable cause) {
        super("Зачисление отклонено. Код причины: " + reasonCode, cause);
        this.studentId = studentId;
        this.courseId = courseId;
        this.reasonCode = reasonCode;
    }

    public String getStudentId() { 
        return studentId; 
    }

    public String getCourseId() { 
        return courseId; 
    }

    public String getReasonCode() { 
        return reasonCode; 
    }

    @Override
    public String toString() {
        return "EnrollmentRejectedException: " + getMessage();
    }
}
