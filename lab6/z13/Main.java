import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        NameNormalizer normalizer = new NameNormalizer(Locale.ENGLISH);

        String rawInput1 = "   JAVA     CoRe   ";
        String rawInput2 = "java core";

        CourseName course1 = new CourseName(rawInput1, normalizer);
        CourseName course2 = new CourseName(rawInput2, normalizer);

        System.out.println("отображение 1: '" + course1.getDisplayValue() + "'");
        System.out.println("ключ 1: '" + course1.getSearchKey() + "'");
        
        System.out.println("отображение 2: '" + course2.getDisplayValue() + "'");
        System.out.println("ключ 2: '" + course2.getSearchKey() + "'");

        System.out.println("конфликт ключей: " + course1.getSearchKey().equals(course2.getSearchKey()));
    }
}
