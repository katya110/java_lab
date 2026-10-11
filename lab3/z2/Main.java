import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        List<CourseCode> list = new ArrayList<>();
        list.add(new CourseCode("CS101", "Java"));
        list.add(new CourseCode("CS102", "Python"));
        list.add(new CourseCode("CS101", "Java"));
        list.add(new CourseCode("CS103", "C++"));
        list.add(new CourseCode("CS102", "Python"));

        System.out.println("Исходный список:");
        for (CourseCode c : list) System.out.println("  " + c);

        Set<CourseCode> unique = new LinkedHashSet<>(list);
        System.out.println("После удаления дубликатов:");
        for (CourseCode c : unique) System.out.println("  " + c);
    }
}
