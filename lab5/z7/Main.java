import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

public class Main {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>(Arrays.asList("Alice", "Bob", "Charlie"));
        
        System.out.println("Первый элемент: " + ListUtils.firstOrThrow(names));
        
        try {
            ListUtils.firstOrThrow(new ArrayList<>());
        } catch (NoSuchElementException e) {
            System.out.println("Ошибка при получении первого элемента: " + e.getMessage());
        }

        ListUtils.swap(names, 0, 2);
        System.out.println("Список после swap(0, 2): " + names);

        List<User> users = Arrays.asList(
            new User(1, "Alice"),
            new User(2, "Bob"),
            new User(3, "Charlie")
        );

        Map<Integer, User> userIndex = ListUtils.indexBy(users, User::getId);
        System.out.println("Индекс пользователей: " + userIndex);

        List<User> usersWithConflict = Arrays.asList(
            new User(1, "Alice"),
            new User(1, "Evil Alice")
        );

        try {
            ListUtils.indexBy(usersWithConflict, User::getId);
        } catch (IllegalStateException e) {
            System.out.println("Ошибка при индексации: " + e.getMessage());
        }
    }
}
