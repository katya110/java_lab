import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Queue;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        Map<Integer, String> catalog = new HashMap<>();
        catalog.put(101, "Java Core");
        System.out.println("Каталог по ID: " + catalog.get(101));

        NavigableSet<Integer> leaderboard = new TreeSet<>(Arrays.asList(50, 120, 85, 10));
        System.out.println("Leaderboard (по убыванию): " + leaderboard.descendingSet());

        Queue<String> queue = new ArrayDeque<>();
        queue.offer("Студент 1");
        queue.offer("Студент 2");
        System.out.println("Очередь (кто первый на выход): " + queue.poll());

        Set<String> tags = new LinkedHashSet<>(Arrays.asList("backend", "java", "backend", "spring"));
        System.out.println("Уникальные теги с порядком: " + tags);

        NavigableMap<Integer, String> timeline = new TreeMap<>();
        timeline.put(2021, "Java 17");
        timeline.put(2018, "Java 11");
        timeline.put(2023, "Java 21");
        System.out.println("Диапазон версий [2018-2021]: " + timeline.subMap(2018, true, 2021, true));

        List<String> items = new ArrayList<>(Arrays.asList("Item A", "Item B", "Item C"));
        System.out.println("Доступ по индексу 1: " + items.get(1));
    }
}
