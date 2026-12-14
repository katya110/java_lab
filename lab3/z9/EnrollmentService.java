public class EnrollmentService {
    private final EnrollmentPolicy policy;

    public EnrollmentService(EnrollmentPolicy policy) {
        this.policy = policy;
    }

    public void enroll(Student student, Course course) {
        if (policy.canEnroll(student, course)) {
            System.out.println("Успешно: " + student.name() + " зачислен на курс " + course.name());
        } else {
            System.out.println("Отказ: " + student.name() + " не прошел проверку для курса " + course.name());
        }
    }
}
