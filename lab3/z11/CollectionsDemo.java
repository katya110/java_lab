import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.TreeMap;

public class CollectionsDemo {
    public static void catalogById() {
        Map<String, Course> catalog = new HashMap<>();
        catalog.put("CS101", new Course("CS101", "Java", 40));
        catalog.put("CS102", new Course("CS102", "Python", 30));
        System.out.println("1. Каталог по ID (HashMap): " + catalog.get("CS101"));
        System.out.println("   get: O(1), put: O(1), память: O(n), порядок: нет");
    }

    public static void leaderboard() {
        Set<Course> board = new java.util.TreeSet<>();
        board.add(new Course("CS101", "Java", 85));
        board.add(new Course("CS102", "Python", 92));
        board.add(new Course("CS103", "C++", 78));
        System.out.println("2. Leaderboard (TreeSet): " + board);
        System.out.println("   add: O(log n), обход: O(n), память: O(n), порядок: по score");
    }

    public static void queue() {
        Queue<String> waitlist = new ArrayDeque<>();
        waitlist.offer("Иванов");
        waitlist.offer("Петров");
        System.out.println("3. Очередь (ArrayDeque): " + waitlist.poll());
        System.out.println("   offer/poll: O(1), память: O(n), порядок: FIFO");
    }

    public static void uniqueTagsWithOrder() {
        Set<String> tags = new LinkedHashSet<>();
        tags.add("java");
        tags.add("oop");
        tags.add("java");
        tags.add("spring");
        System.out.println("4. Уникальные теги с порядком (LinkedHashSet): " + tags);
        System.out.println("   add: O(1), память: O(n), порядок: вставки");
    }

    public static void rangeSearch() {
        TreeMap<Integer, Course> byScore = new TreeMap<>();
        byScore.put(78, new Course("CS103", "C++", 78));
        byScore.put(85, new Course("CS101", "Java", 85));
        byScore.put(92, new Course("CS102", "Python", 92));
        System.out.println("5. Диапазонный поиск (TreeMap subMap 80..90): " + byScore.subMap(80, 90));
        System.out.println("   get: O(log n), subMap: O(log n), память: O(n), порядок: по ключу");
    }

    public static void frequentIndexAccess() {
        List<Course> list = new ArrayList<>();
        list.add(new Course("CS101", "Java", 40));
        list.add(new Course("CS102", "Python", 30));
        list.add(new Course("CS103", "C++", 50));
        System.out.println("6. Частый доступ по индексу (ArrayList): " + list.get(1));
        System.out.println("   get(i): O(1), add в конец: O(1), память: O(n), порядок: вставки");
    }
}
