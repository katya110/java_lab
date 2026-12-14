import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        System.out.println("Правильная реализация:");
        Set<GoodCourse> goodSet = new HashSet<>();
        Map<GoodCourse, String> goodMap = new HashMap<>();

        GoodCourse goodCourse = new GoodCourse("CS-101", "Java Basics");
        goodSet.add(goodCourse);
        goodMap.put(goodCourse, "Active");

        System.out.println("До изменения name (Set): " + goodSet.contains(goodCourse));
        
        goodCourse.setName("Java Advanced");
        
        System.out.println("После изменения name (Set): " + goodSet.contains(goodCourse));
        System.out.println("После изменения name (Map): " + goodMap.containsKey(goodCourse));

        System.out.println();
        System.out.println("Нарушение контракта:");
        Set<BadCourse> badSet = new HashSet<>();
        Map<BadCourse, String> badMap = new HashMap<>();

        BadCourse badCourse = new BadCourse("CS-102", "Spring Basics");
        badSet.add(badCourse);
        badMap.put(badCourse, "Active");

        System.out.println("До изменения name (Set): " + badSet.contains(badCourse));
        
        badCourse.setName("Spring Advanced");
        
        System.out.println("После изменения name (Set): " + badSet.contains(badCourse));
        System.out.println("После изменения name (Map): " + badMap.containsKey(badCourse));
    }
}
