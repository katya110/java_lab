import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Integer> standardList = Arrays.asList(45, 10, 60, 15);
        List<Integer> largeList = Arrays.asList(10, 20, 30, 40, 50, 60, 70, 80);
        List<Integer> emptyList = Collections.emptyList();

        System.out.println("сценарий 1: базовая агрегация (последовательный стрим)");
        System.out.println("входные данные: " + standardList);
        System.out.println("результат: " + standardList.stream().collect(CustomCollectors.toCourseSummary()));

        System.out.println("\nсценарий 2: агрегация с дроблением (параллельный стрим)");
        System.out.println("входные данные: " + largeList);
        System.out.println("результат: " + largeList.parallelStream().collect(CustomCollectors.toCourseSummary()));
        System.out.println("(здесь алгоритм доказал работоспособность метода merge для склеивания потоков)");

        System.out.println("\nсценарий 3: пустой источник данных");
        System.out.println("входные данные: " + emptyList);
        System.out.println("результат: " + emptyList.stream().collect(CustomCollectors.toCourseSummary()));
    }
}
