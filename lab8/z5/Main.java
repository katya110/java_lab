import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        CourseFinder finder = new CourseFinder();
        
        List<Course> courses = Arrays.asList(
            new Course("java core", 40),
            new Course("spring boot", 60),
            new Course("sql basics", 20)
        );
        List<Course> emptyList = Collections.emptyList();

        System.out.println("заполненный список:");
        for (Course c : courses) {
            System.out.println("  - " + c);
        }
        System.out.println("результат поиска: " + finder.getLongestCourseNameOrDefault(courses, "курс не найден"));
        
        System.out.println("\nпустой список: []");
        System.out.println("результат поиска: " + finder.getLongestCourseNameOrDefault(emptyList, "курс не найден"));
    }
}
