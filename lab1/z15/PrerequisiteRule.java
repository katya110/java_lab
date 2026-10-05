public class PrerequisiteRule implements EnrollmentRule {
    @Override
    public EnrollmentResult check(Student student, Course course) {
        if (student.getCompletedCourses() >= course.getRequiredPrereq()) {
            return new Accepted("предварительные курсы пройдены");
        }
        return new Rejected("не хватает предварительных курсов");
    }
}