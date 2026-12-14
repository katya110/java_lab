public class DetailedCourseFormatter implements CourseFormatter {
    @Override
    public String format(Course course) {
        return String.format("Курс: %s\nПродолжительность: %d часов\nОписание: %s", 
                course.name(), course.duration(), course.description());
    }
}
