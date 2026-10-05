public class Main {
    public static void main(String[] args) {
        EnrollmentService service = new EnrollmentService();

        System.out.println("1) отказ из-за переполнения");
        Student s1 = new Student("s1", "Анна");
        Course c1 = new Course("c1", "Java", 0);
        try {
            service.enroll(s1, c1);
        } catch (EnrollmentRejectedException e) {
            System.out.println("toString: " + e);
            System.out.println("message: " + e.getMessage());
            System.out.println("studentId: " + e.getStudentId());
            System.out.println("courseId: " + e.getCourseId());
            System.out.println("reasonCode: " + e.getReasonCode());
            System.out.println("cause: " + e.getCause());
        }

        System.out.println("\n2) отказ из-за неверного ввода");
        Student s2 = null;
        Course c2 = new Course("c2", "Python", 10);
        try {
            service.enroll(s2, c2);
        } catch (EnrollmentRejectedException e) {
            System.out.println("toString: " + e);
            System.out.println("message: " + e.getMessage());
            System.out.println("reasonCode: " + e.getReasonCode());
            System.out.println("cause: " + e.getCause());
        }
    }
}
