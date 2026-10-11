import java.util.ArrayList;
import java.util.List;

public class Registrations {
    public static void demo() {
        List<String> list = new ArrayList<>();
        list.add("Иванов");
        list.add("Петров");
        list.add("Сидоров");
        list.add("Иванов");
        list.add("Кузнецов");
        System.out.println("Исходный список: " + list);

        list.add(2, "Смирнов");
        System.out.println("После вставки: " + list);

        list.remove("Сидоров");
        System.out.println("После удаления: " + list);

        List<String> duplicates = new ArrayList<>();
        for (int i = 0; i < list.size(); i++) {
            for (int j = i + 1; j < list.size(); j++) {
                if (list.get(i).equals(list.get(j)) && !duplicates.contains(list.get(i))) {
                    duplicates.add(list.get(i));
                }
            }
        }
        System.out.println("Дубликаты: " + duplicates);
    }
}
