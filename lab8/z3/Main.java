import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        DurationAggregator aggregator = new DurationAggregator();
        
        List<CourseDuration> data = Arrays.asList(
            new CourseDuration(20), 
            new CourseDuration(30)
        );
        List<CourseDuration> empty = Collections.emptyList();

        System.out.println("набор данных: " + data);
        System.out.println("результат (правильная identity 0): " + aggregator.calculateTotalCorrectly(data));
        System.out.println("результат (ошибочная identity 10, sequential): " + aggregator.calculateTotalIncorrectly(data));
        System.out.println("результат (ошибочная identity 10, parallel): " + aggregator.calculateParallelIncorrectly(data));
        
        System.out.println();
        
        System.out.println("пустой набор данных: " + empty);
        System.out.println("результат пустого списка (правильная identity): " + aggregator.calculateTotalCorrectly(empty));
        System.out.println("результат пустого списка (ошибочная identity): " + aggregator.calculateTotalIncorrectly(empty));
    }
}
