import java.util.Arrays;
import java.util.List;

public class Main {
    private static void printList(String title, List<Course> list) {
        System.out.println(title);
        for (Course c : list) {
            System.out.println("  - " + c);
        }
    }

    public static void main(String[] args) {
        Course c1 = new Course("j101", Level.BEGINNER, 20);
        Course c2 = new Course("s201", Level.INTERMEDIATE, 40);
        Course c3 = new Course("j102", Level.BEGINNER, 20);
        Course c4 = new Course("a301", Level.ADVANCED, 60);

        List<Course> input1 = Arrays.asList(c1, c2, c3, c4);
        List<Course> input2 = Arrays.asList(c4, c3, c2, c1);

        CourseSorter sorter = new CourseSorter();

        printList("исходный набор 1:", input1);
        printList("результат сортировки 1:", sorter.sortDeterministically(input1));
        
        System.out.println();
        
        printList("исходный набор 2:", input2);
        printList("результат сортировки 2:", sorter.sortDeterministically(input2));
    }
}
