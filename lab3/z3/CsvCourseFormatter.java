public class CsvCourseFormatter implements CourseFormatter {
    @Override
    public String format(Course course) {
        return course.name() + ";" + course.duration() + ";" + course.description();
    }
}
