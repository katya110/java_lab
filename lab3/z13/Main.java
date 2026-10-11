import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        InvertedIndex index = new InvertedIndex();

        Tag java = new Tag("java");
        Tag oop = new Tag("oop");
        Tag spring = new Tag("spring");
        Tag python = new Tag("python");

        index.addCourse("CS101", new HashSet<>(Arrays.asList(java, oop)));
        index.addCourse("CS102", new HashSet<>(Arrays.asList(python, oop)));
        index.addCourse("CS103", new HashSet<>(Arrays.asList(java, spring)));
        index.print();

        System.out.println();
        System.out.println("Поиск по тегам [java, oop]: " + index.findByTags(new HashSet<>(Arrays.asList(java, oop))));
        System.out.println("Поиск по тегам [java]: " + index.findByTags(new HashSet<>(Arrays.asList(java))));
        System.out.println("Поиск по тегам [python, spring]: " + index.findByTags(new HashSet<>(Arrays.asList(python, spring))));

        System.out.println();
        System.out.println("Удаляем CS101:");
        index.removeCourse("CS101");
        index.print();
    }
}
