import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<OnlineCourse> onlineCourses = Arrays.asList(
            new OnlineCourse("Java Core"),
            new OnlineCourse("Spring Boot")
        );

        List<Course> allCourses = new ArrayList<>();
        allCourses.add(new Course("Высшая математика"));

        System.out.println("Исходный список всех курсов (Consumer): " + allCourses);
        System.out.println("Список для добавления (Producer): " + onlineCourses);

        CollectionUtils.copy(onlineCourses, allCourses);

        System.out.println();
        System.out.println("Итоговый список всех курсов после вызова copy():");
        System.out.println(allCourses);
    }
}
