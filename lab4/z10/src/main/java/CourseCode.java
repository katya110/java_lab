public class CourseCode {
    public static String normalize(String code) {
        if (code == null || code.trim().isEmpty()) {
            throw new IllegalArgumentException("Код не может быть пустым");
        }
        String trimmed = code.trim();
        if (!trimmed.matches("^[a-zA-Z]+-\\d+$")) {
            throw new IllegalArgumentException("Неверный формат кода, ожидается 'БУКВЫ-ЦИФРЫ'");
        }
        return trimmed.toUpperCase();
    }
}
