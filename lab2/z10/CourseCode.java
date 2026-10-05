public class CourseCode {
    private final String value;

    public CourseCode(String value) {
        this.value = normalize(value);
    }

    public static String normalize(String raw) {
        if (raw == null) {
            throw new IllegalArgumentException("код не может быть null");
        }
        String trimmed = raw.trim().toUpperCase();
        String cleaned = trimmed.replaceAll("\\s+", "-");
        if (!cleaned.matches("^[A-Z0-9]+(-[A-Z0-9]+)*$")) {
            throw new IllegalArgumentException("недопустимый код: " + raw);
        }
        if (cleaned.length() < 3 || cleaned.length() > 20) {
            throw new IllegalArgumentException("длина кода от 3 до 20: " + raw);
        }
        return cleaned;
    }

    public String getValue() { return value; }
}
