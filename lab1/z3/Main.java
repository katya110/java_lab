public class Main {
    public static void main(String[] args) {
        Course course = new Course("Java Basics", 20);

        System.out.println("before adding BriefCourseFormatter");
        CourseFormatter[] formatters = {
            new CompactCourseFormatter(),
            new DetailedCourseFormatter()
        };
        int i = 1;
        for (CourseFormatter f : formatters) {
            System.out.println(i + ") " + f.format(course));
            i++;
        }

        System.out.println("\nafter adding BriefCourseFormatter");
        CourseFormatter[] all = {
            new CompactCourseFormatter(),
            new DetailedCourseFormatter(),
            new BriefCourseFormatter()
        };
        i = 1;
        for (CourseFormatter f : all) {
            System.out.println(i + ") " + f.format(course));
            i++;
        }
    }
}