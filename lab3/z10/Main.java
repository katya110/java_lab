import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Course c1 = new Course("CS101", "Java", 40);
        Course c2 = new Course("CS101", "Java Basics", 40);
        Course c3 = new Course("CS102", "Python", 30);

        Set<Course> set = new HashSet<>();
        set.add(c1);
        set.add(c2);
        set.add(c3);
        System.out.println("HashSet (equals по id): " + set.size() + " элемента — " + set);

        Map<Course, String> map = new HashMap<>();
        map.put(c1, "первый семестр");
        System.out.println("Положили в Map: " + map.get(c1));

        c1.title = "Обновлённый Java";
        System.out.println("Меняем title (не участвует в hash): " + map.get(c1));

        System.out.println();
        System.out.println("Теперь меняем id — поле, участвующее в hashCode:");
        MutableCourse m1 = new MutableCourse("CS201", "Go");
        Map<MutableCourse, String> map2 = new HashMap<>();
        map2.put(m1, "ключ найден");
        System.out.println("До изменения: " + map2.get(m1));

        m1.id = "CS999";
        System.out.println("После изменения id: " + map2.get(m1));
        System.out.println("Содержит ли Map ключ? " + map2.containsKey(m1));
        System.out.println("Размер Map: " + map2.size() + " (ключ физически есть, но найти его нельзя)");
    }
}
