public class ParseResult {
    private final Course course;
    private final String error;

    private ParseResult(Course course, String error) {
        this.course = course;
        this.error = error;
    }

    public static ParseResult ok(Course course) { return new ParseResult(course, null); }
    public static ParseResult fail(String error) { return new ParseResult(null, error); }

    public boolean isSuccess() { return course != null; }
    public Course getCourse() { return course; }
    public String getError() { return error; }
}
