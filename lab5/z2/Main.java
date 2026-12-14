import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        List<CourseCode> rawCodes = new ArrayList<>();
        rawCodes.add(new CourseCode("CS-101"));
        rawCodes.add(new CourseCode("MATH-202"));
        rawCodes.add(new CourseCode("CS-101"));
        rawCodes.add(new CourseCode("PHYS-10"));
        rawCodes.add(new CourseCode("MATH-202"));

        System.out.println("Исходный список с дубликатами: " + rawCodes);

        Set<CourseCode> uniqueCodes = new LinkedHashSet<>(rawCodes);
        List<CourseCode> deduplicatedList = new ArrayList<>(uniqueCodes);

        System.out.println("Список без дубликатов (с сохранением порядка): " + deduplicatedList);
    }
}
