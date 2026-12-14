import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        RegistrationManager manager = new RegistrationManager();
        
        manager.register("Alice");
        manager.register("Bob");
        manager.register("David");
        
        manager.insert(1, "Charlie");
        manager.remove("David");
        
        manager.register("Alice");
        manager.register("Bob");

        System.out.println("Последовательность регистраций: " + manager.getRegistrations());
        System.out.println("Найденные дубликаты: " + manager.findDuplicates());

        int size = 50_000;
        List<Integer> arrayList = new ArrayList<>(size);
        List<Integer> linkedList = new LinkedList<>();

        for (int i = 0; i < size; i++) {
            arrayList.add(i);
            linkedList.add(i);
        }

        long start = System.nanoTime();
        long sum1 = 0;
        for (Integer n : arrayList) {
            sum1 += n;
        }
        long arrayListTraversal = System.nanoTime() - start;

        start = System.nanoTime();
        long sum2 = 0;
        for (Integer n : linkedList) {
            sum2 += n;
        }
        long linkedListTraversal = System.nanoTime() - start;

        int midIndex = size / 2;
        
        start = System.nanoTime();
        arrayList.get(midIndex);
        long arrayListGet = System.nanoTime() - start;

        start = System.nanoTime();
        linkedList.get(midIndex);
        long linkedListGet = System.nanoTime() - start;

        System.out.println();
        System.out.println("Измерения:");
        System.out.println("ArrayList (Обход, ns): " + arrayListTraversal);
        System.out.println("LinkedList (Обход, ns): " + linkedListTraversal);
        System.out.println("ArrayList (Чтение по индексу, ns): " + arrayListGet);
        System.out.println("LinkedList (Чтение по индексу, ns): " + linkedListGet);
    }
}
