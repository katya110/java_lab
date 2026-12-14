public class CourseCompletionMetrics {
    private int enrollments;
    private int completions;

    public void record(boolean completed) {
        enrollments++;
        if (completed) {
            completions++;
        }
    }

    public int getEnrollments() {
        return enrollments;
    }

    public double getCompletionRate() {
        return enrollments == 0 ? 0.0 : (double) completions / enrollments;
    }
}
