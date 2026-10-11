import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        List<String> strings = Arrays.asList("Java", "Python", "C++");
        System.out.println("Первый элемент: " + GenericMethods.firstOrThrow(strings));

        GenericMethods.swap(strings, 0, 2);
        System.out.println("После swap(0, 2): " + strings);

        Map<Integer, String> index = GenericMethods.indexBy(strings, String::length);
        System.out.println("Индекс по длине: " + index);

        try {
            List<String> duplicates = Arrays.asList("Java", "Go", "C#");
            GenericMethods.indexBy(duplicates, String::length);
        } catch (IllegalStateException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        try {
            GenericMethods.firstOrThrow(Arrays.asList());
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
