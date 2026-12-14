import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        InvertedIndex<String, String> index = new InvertedIndex<>();

        index.add("CS-101", new HashSet<>(Arrays.asList("java", "backend", "basics")));
        index.add("CS-102", new HashSet<>(Arrays.asList("java", "spring")));
        index.add("DB-201", new HashSet<>(Arrays.asList("sql", "backend")));

        index.printIndex();

        Set<String> searchTags = new HashSet<>(Arrays.asList("java", "backend"));
        System.out.println("Пересечение для " + searchTags + ": " + index.intersect(searchTags));

        System.out.println("Удаляем курс CS-101...");
        index.remove("CS-101", new HashSet<>(Arrays.asList("java", "backend", "basics")));
        
        index.printIndex();
    }
}
