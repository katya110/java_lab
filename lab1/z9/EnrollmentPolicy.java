public interface EnrollmentPolicy {
    boolean check(Student student, Course course);
}