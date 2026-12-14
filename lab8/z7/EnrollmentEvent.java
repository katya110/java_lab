public class EnrollmentEvent {
    private final String studentId;
    private final String courseCode;
    private final String level;
    private final boolean completed;

    public EnrollmentEvent(String studentId, String courseCode, String level, boolean completed) {
        this.studentId = studentId;
        this.courseCode = courseCode;
        this.level = level;
        this.completed = completed;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public String getLevel() {
        return level;
    }

    public boolean isCompleted() {
        return completed;
    }

    @Override
    public String toString() {
        return "студент=" + studentId + ", курс=" + courseCode + ", уровень=" + level + ", завершен=" + completed;
    }
}
