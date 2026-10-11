import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class SafeRemove {
    public static void viaIterator() {
        List<String> list = new ArrayList<>();
        list.add("Java");
        list.add("Python");
        list.add("C++");
        list.add("Java");
        System.out.println("Исходный (iterator): " + list);

        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().equals("Java")) {
                it.remove();
            }
        }
        System.out.println("После удаления через iterator: " + list);
    }

    public static void viaRemoveIf() {
        List<String> list = new ArrayList<>();
        list.add("Java");
        list.add("Python");
        list.add("C++");
        list.add("Java");
        System.out.println("Исходный (removeIf): " + list);

        list.removeIf(s -> s.equals("Java"));
        System.out.println("После удаления через removeIf: " + list);
    }
}
