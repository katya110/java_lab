public class CompactFormatter implements Formatter<Course> {
    @Override
    public String format(Course course) {
        return course.getTitle() + " (" + course.getHours() + "h)";
    }
}