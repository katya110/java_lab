public class DetailedCourseFormatter implements CourseFormatter {
    @Override
    public String format(Course course) {
        return "Курс: " + course.name() + "\nЧасы: " + course.duration() + "\nОписание: " + course.description();
    }
}
