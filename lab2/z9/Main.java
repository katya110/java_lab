public class Main {
    public static void main(String[] args) {
        System.out.println("Тестирование граничных значений (мин: 10, макс: 100)\n");

        testCase("ниже минимума (9)", 9, false);
        testCase("ровно минимум (10)", 10, true);
        testCase("нормальное значение (50)", 50, true);
        testCase("ровно максимум (100)", 100, true);
        testCase("выше максимума (101)", 101, false);
    }

    private static void testCase(String description, int duration, boolean shouldSucceed) {
        try {
            Course course = new Course("Java", duration);
            if (shouldSucceed) {
                System.out.println("[PASS] " + description + " -> успешно, duration = " + course.getDuration());
            } else {
                System.out.println("[FAIL] " + description + " -> ожидалось исключение, но курс создан");
            }
        } catch (IllegalArgumentException e) {
            if (!shouldSucceed) {
                System.out.println("[PASS] " + description + " -> ожидаемое исключение: " + e.getMessage());
            } else {
                System.out.println("[FAIL] " + description + " -> неожиданное исключение: " + e.getMessage());
            }
        }
    }
}
