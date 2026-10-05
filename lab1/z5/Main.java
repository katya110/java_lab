public class Main {
    public static void main(String[] args) {
        Course course = new Course("c1", "Java", 20);

        System.out.println("Identifiable: " + course.getId());

        CoursePolicy policy = new AgePolicy(10);
        System.out.println("CoursePolicy: " + policy.check(course));

        Formatter<Course> formatter = new CompactFormatter();
        System.out.println("Formatter: " + formatter.format(course));

        ClockProvider clock = new SystemClock();
        System.out.println("ClockProvider: " + clock.now());
    }
}