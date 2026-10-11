import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(3, 7, 2, 9, 4);
        System.out.println("Максимум в Integer: " + MaxFinder.max(numbers));

        List<String> words = Arrays.asList("Java", "Python", "C++", "Go");
        System.out.println("Максимум в String: " + MaxFinder.max(words));

        List<Course> courses = Arrays.asList(
            new Course("Java", 40),
            new Course("Python", 30),
            new Course("C++", 50)
        );
        System.out.println("Максимум в Course: " + MaxFinder.max(courses));
    }
}
