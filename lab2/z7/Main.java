import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        CourseRepository repo = new CourseRepository();
        EnrollmentService enrollment = new EnrollmentService();

        System.out.println("1) findCourse — Optional (не найдено = нормальный результат)");
        Optional<Course> found = repo.findCourse("c1");
        System.out.println("c1: " + found.map(Course::getTitle).orElse("не найден"));
        Optional<Course> missing = repo.findCourse("c99");
        System.out.println("c99: " + missing.map(Course::getTitle).orElse("не найден"));

        System.out.println("\n2) parseCourse — типизированный результат");
        ParseResult ok = CourseParser.parseCourse("c3,SQL,3000");
        System.out.println("успех: " + (ok.isSuccess() ? ok.getCourse().getTitle() : "ошибка"));
        ParseResult fail = CourseParser.parseCourse("bad,line");
        System.out.println("ошибка: " + (fail.isSuccess() ? fail.getCourse().getTitle() : fail.getError()));

        System.out.println("\n3) enroll — checked exception (ожидаемая бизнес-ошибка)");
        try {
            Course c = repo.findCourse("c1").get();
            enrollment.enroll("s1", c);
            System.out.println("s1 зачислен на Java");
        } catch (EnrollmentRejectedException e) {
            System.out.println("отказ: " + e.getMessage());
        }
        try {
            enrollment.enroll("", new Course("c9", "X", 1000));
        } catch (EnrollmentRejectedException e) {
            System.out.println("отказ: " + e.getMessage());
        }

        System.out.println("\n4) calculatePrice — unchecked exception (программная ошибка)");
        Course c = repo.findCourse("c2").get();
        System.out.println("Python за 3 месяца: " + PriceCalculator.calculatePrice(c, 3) + " руб");
        try {
            PriceCalculator.calculatePrice(c, 0);
        } catch (IllegalArgumentException e) {
            System.out.println("программная ошибка: " + e.getMessage());
        }
    }
}
