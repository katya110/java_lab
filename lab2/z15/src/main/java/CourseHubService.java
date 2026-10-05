public class CourseHubService {
    private final EnrollmentValidator validator;
    private final EnrollmentRepository repository;

    public CourseHubService(EnrollmentValidator validator, EnrollmentRepository repository) {
        this.validator = validator;
        this.repository = repository;
    }

    public CourseHubResult enroll(String studentId, String courseId, int age) {
        try {
            validator.validate(studentId, courseId, age);
            repository.save(studentId, courseId);
            return CourseHubResult.success();
        } catch (IllegalArgumentException e) {
            return CourseHubResult.failure(ErrorCode.INVALID_INPUT, "Неверные данные", e);
        } catch (EnrollmentRejectedException e) {
            return CourseHubResult.failure(ErrorCode.REJECTED, e.getMessage(), e);
        } catch (InfrastructureException e) {
            return CourseHubResult.failure(ErrorCode.INFRASTRUCTURE_ERROR, "Сбой системы", e);
        } catch (RuntimeException e) {
            return CourseHubResult.failure(ErrorCode.INTERNAL_ERROR, "Внутренняя ошибка", e);
        }
    }
}
