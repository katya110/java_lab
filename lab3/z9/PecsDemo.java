import java.util.ArrayList;
import java.util.List;

public class PecsDemo {
    public static void copy(List<? extends Course> src, List<? super Course> dest) {
        for (Course c : src) {
            dest.add(c);
        }
    }

    public static void demo() {
        List<Course> courses = new ArrayList<>();
        courses.add(new Course("Java", 40));
        courses.add(new Course("Python", 30));

        List<Object> objects = new ArrayList<>();
        objects.add("Строка");

        copy(courses, objects);
        System.out.println("Список объектов после копирования: " + objects);

        Object first = objects.get(0);
        System.out.println("Чтение из List<? super Course> дает только Object: " + first);
    }
}
