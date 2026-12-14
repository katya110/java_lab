public class CourseCode {
    private final String prefix;
    private final int number;

    public CourseCode(String prefix, int number) {
        this.prefix = prefix;
        this.number = number;
    }

    @Override
    public String toString() {
        return "префикс: " + prefix + ", номер: " + number;
    }
}
