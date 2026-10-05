public interface EnrollmentRule {
    EnrollmentResult check(Student student, Course course);
}