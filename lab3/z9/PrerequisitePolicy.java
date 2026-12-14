public class PrerequisitePolicy implements EnrollmentPolicy {
    @Override
    public boolean canEnroll(Student student, Course course) {
        if (course.requiredPrerequisite() == null || course.requiredPrerequisite().isEmpty()) {
            return true;
        }
        return student.completedCourses().contains(course.requiredPrerequisite());
    }
}
