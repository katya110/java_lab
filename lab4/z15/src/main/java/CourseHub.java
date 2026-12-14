public class CourseHub {
    private final DatabaseProvider dbProvider;

    public CourseHub(DatabaseProvider dbProvider) {
        this.dbProvider = dbProvider;
    }

    public OperationResult enroll(String studentId, String courseId) {
        if (studentId == null || courseId == null) {
            throw new IllegalArgumentException("Идентификаторы не могут быть null");
        }
        if (studentId.trim().isEmpty() || courseId.trim().isEmpty()) {
            return new OperationResult(ErrorCode.INVALID_INPUT, "Пустые идентификаторы");
        }
        if (!courseId.matches("^[A-Z0-9-]+$")) {
            return new OperationResult(ErrorCode.INVALID_INPUT, "Неверный формат кода курса");
        }

        try (DbConnection conn = dbProvider.getConnection()) {
            Course course = conn.findCourse(courseId);
            if (course == null) {
                return new OperationResult(ErrorCode.COURSE_NOT_FOUND, "Курс не найден");
            }
            
            course.reserveSeat();
            conn.saveCourse(course);
            
            return new OperationResult(ErrorCode.SUCCESS, "Зачисление прошло успешно");
            
        } catch (DataAccessException e) {
            return new OperationResult(ErrorCode.SYSTEM_ERROR, "Сбой базы данных: " + e.getMessage());
        } catch (BusinessRuleException e) {
            return new OperationResult(e.getErrorCode(), e.getMessage());
        }
    }
}
