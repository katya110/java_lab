import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> list1 = new ArrayList<>(List.of("Курс1", "Курс2", "Курс3", "Курс4"));
        
        System.out.println("Исходный список: " + list1);
        
        try {
            for (String item : list1) {
                if ("Курс2".equals(item)) {
                    list1.remove(item);
                }
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("Сбой при удалении в цикле for-each: " + e.getClass().getSimpleName());
        }

        List<String> list2 = new ArrayList<>(List.of("Курс1", "Курс2", "Курс3", "Курс4"));
        Iterator<String> iterator = list2.iterator();
        while (iterator.hasNext()) {
            String item = iterator.next();
            if ("Курс2".equals(item)) {
                iterator.remove();
            }
        }
        System.out.println("Удаление через Iterator: " + list2);

        List<String> list3 = new ArrayList<>(List.of("Курс1", "Курс2", "Курс3", "Курс4"));
        list3.removeIf(item -> "Курс2".equals(item));
        System.out.println("Удаление через removeIf: " + list3);
    }
}
