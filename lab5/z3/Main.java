import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Map<String, Course> index = new HashMap<>();

        Course course1 = new Course("CS-101", "Java Core");
        index.putIfAbsent(course1.getId(), course1);

        Course duplicateCourse = new Course("CS-101", "Java Advanced (Попытка перезаписи)");
        Course existing = index.putIfAbsent(duplicateCourse.getId(), duplicateCourse);
        
        if (existing != null) {
            System.out.println("Отклонено: курс с ID " + duplicateCourse.getId() + " уже существует -> " + existing);
        }

        index.computeIfAbsent("CS-102", id -> {
            System.out.println("Инициализация нового курса по ключу: " + id);
            return new Course(id, "Spring Framework");
        });

        index.computeIfAbsent("CS-101", id -> {
            System.out.println("ЭТОТ ТЕКСТ НЕ ВЫВЕДЕТСЯ");
            return new Course(id, "Случайный курс");
        });

        System.out.println("Проверка через containsKey 'CS-101': " + index.containsKey("CS-101"));
        System.out.println("Результат get 'CS-101': " + index.get("CS-101"));
        System.out.println("Результат get 'UNKNOWN': " + index.get("UNKNOWN"));
        
        System.out.println("Итоговое состояние индекса: " + index);
    }
}
