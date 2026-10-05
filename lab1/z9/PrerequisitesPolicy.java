public class PrerequisitesPolicy implements EnrollmentPolicy {
    private final int minCompleted;

    public PrerequisitesPolicy(int minCompleted) {
        this.minCompleted = minCompleted;
    }

    @Override
    public boolean check(Student student, Course course) {
        return student.getCompletedCourses() >= minCompleted;
    }
}