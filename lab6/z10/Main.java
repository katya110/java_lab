import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        DateParser parser = new DateParser("дата старта курса");

        List<String> inputs = Arrays.asList(
            "29.02.2024",
            "29.02.2023",
            "31.04.2024",
            "15.12.2024 лишний текст"
        );

        for (String input : inputs) {
            try {
                LocalDate result = parser.parse(input);
                System.out.println("успешно: " + input + " -> " + result);
            } catch (IllegalArgumentException e) {
                System.out.println("ошибка: " + e.getMessage());
                System.out.println("внутренняя причина: " + e.getCause().getMessage());
                System.out.println();
            }
        }
    }
}
