import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        System.out.println("Случай 1: findCourse (Optional)");
        System.out.println("Ищем Java: " + findCourse("Java").orElse("Не найдено"));
        System.out.println("Ищем C++: " + findCourse("C++").orElse("Не найдено"));

        System.out.println();
        System.out.println("Случай 2: enroll (Типизированный Result)");
        System.out.println("Зачисление на Java: " + enroll("Java"));
        System.out.println("Зачисление на закрытый C++: " + enroll("C++"));
    }

    static Optional<String> findCourse(String query) {
        if ("Java".equals(query)) return Optional.of("Базовый курс Java");
        return Optional.empty();
    }

    static int parseCourse(String data) {
        if (data == null) throw new IllegalArgumentException("Данные не могут быть null");
        return Integer.parseInt(data);
    }

    static EnrollmentResult enroll(String courseId) {
        if ("Java".equals(courseId)) return new Success();
        return new Failure("Курс закрыт или нет мест");
    }

    static int calculatePrice(String courseId) throws ExternalBillingException {
        if ("ERROR".equals(courseId)) throw new ExternalBillingException("Биллинг недоступен");
        return 1000;
    }

    static class ExternalBillingException extends Exception {
        public ExternalBillingException(String msg) { super(msg); }
    }

    sealed interface EnrollmentResult permits Success, Failure {}
    record Success() implements EnrollmentResult {}
    record Failure(String reason) implements EnrollmentResult {}
}
