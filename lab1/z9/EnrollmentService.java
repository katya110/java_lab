public class EnrollmentService {
    private final EnrollmentPolicy policy;

    public EnrollmentService(EnrollmentPolicy policy) {
        this.policy = policy;
    }

    public void enroll(Student student, Course course) {
        if (policy.check(student, course)) {
            System.out.println(student.getName() + " зачислен на " + course.getTitle());
        } else {
            System.out.println(student.getName() + " не может быть зачислен на " + course.getTitle());
        }
    }
}