import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Compare {
    public static void demo() {
        int n = 100000;
        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            arrayList.add(i);
            linkedList.add(i);
        }

        long start = System.nanoTime();
        long sumA = 0;
        for (int i = 0; i < n; i++) sumA += arrayList.get(i);
        long timeAIndex = System.nanoTime() - start;

        start = System.nanoTime();
        long sumL = 0;
        for (int i = 0; i < n; i++) sumL += linkedList.get(i);
        long timeLIndex = System.nanoTime() - start;

        start = System.nanoTime();
        long sumAIter = 0;
        for (Integer v : arrayList) sumAIter += v;
        long timeAIter = System.nanoTime() - start;

        start = System.nanoTime();
        long sumLIter = 0;
        for (Integer v : linkedList) sumLIter += v;
        long timeLIter = System.nanoTime() - start;

        System.out.println("Чтение по индексу ArrayList: " + timeAIndex / 1_000_000 + " мс");
        System.out.println("Чтение по индексу LinkedList: " + timeLIndex / 1_000_000 + " мс");
        System.out.println("Обход ArrayList: " + timeAIter / 1_000_000 + " мс");
        System.out.println("Обход LinkedList: " + timeLIter / 1_000_000 + " мс");
    }
}
