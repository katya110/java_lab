public class BriefCourseFormatter implements CourseFormatter {
    @Override
    public String format(Course course) {
        return course.title;
    }
}