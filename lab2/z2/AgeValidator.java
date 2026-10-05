public class AgeValidator {
    public static void setAge(int age) {
        if (age < 0) throw new IllegalArgumentException("возраст не может быть отрицательным");
    }
}
