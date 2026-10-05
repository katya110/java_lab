public class DetailedCourseFormatter implements CourseFormatter {
    @Override
    public String format(Course course) {
        return "Title: " + course.title + "\nDuration: " + course.hours + " hours";
    }
}