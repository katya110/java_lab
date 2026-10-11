import java.util.ArrayList;
import java.util.List;

public class UnsafeRemove {
    public static void demo() {
        List<String> list = new ArrayList<>();
        list.add("Java");
        list.add("Python");
        list.add("C++");
        list.add("Java");
        System.out.println("Исходный список: " + list);

        try {
            for (String s : list) {
                if (s.equals("Java")) {
                    list.remove(s);
                }
            }
            System.out.println("После удаления: " + list);
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getClass().getSimpleName() + " — " + e.getMessage());
        }
    }
}
