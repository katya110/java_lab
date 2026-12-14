import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        CourseCodeParser parser = new CourseCodeParser();

        List<String> inputs = Arrays.asList(
            "JAVA-101",
            "CS-202",
            " MATH-101",
            "CS-202 ",
            "java-101",
            "CS-ABC",
            "CS-101-ADV",
            "CS-101\u200B"
        );

        for (String input : inputs) {
            try {
                CourseCode result = parser.parse(input);
                System.out.println("успешно: " + input + " -> " + result);
            } catch (IllegalArgumentException e) {
                System.out.println("ошибка: " + e.getMessage());
            }
        }
    }
}
