public class Student {
    private final String id;
    private int completedCourses;
    private int previousAttempts;

    public Student(String id, int completedCourses, int previousAttempts) {
        this.id = id;
        this.completedCourses = completedCourses;
        this.previousAttempts = previousAttempts;
    }

    public String getId() { return id; }
    public int getCompletedCourses() { return completedCourses; }
    public int getPreviousAttempts() { return previousAttempts; }
}
