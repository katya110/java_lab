public class Main {
    public static void main(String[] args) {
        System.out.println("Параметризованный тест: нормализация CourseCode\n");

        Object[][] validCases = {
            {"  java 101  ", "JAVA-101"},
            {"python", "PYTHON"},
            {"CS-202", "CS-202"},
            {"data science", "DATA-SCIENCE"},
            {"  AI-ML-2024  ", "AI-ML-2024"},
        };

        int passed = 0, failed = 0;
        for (Object[] c : validCases) {
            String input = (String) c[0];
            String expected = (String) c[1];
            String displayName = "нормализация(\"" + input + "\") = \"" + expected + "\"";
            try {
                String actual = CourseCode.normalize(input);
                if (actual.equals(expected)) {
                    System.out.println("[PASS] " + displayName);
                    passed++;
                } else {
                    System.out.println("[FAIL] " + displayName + " -> получено \"" + actual + "\"");
                    failed++;
                }
            } catch (Exception e) {
                System.out.println("[FAIL] " + displayName + " -> исключение: " + e.getMessage());
                failed++;
            }
        }

        System.out.println("\nПараметризованный тест: недопустимые коды\n");

        String[] invalidCases = {
            "",
            "ab",
            "code with !",
            "a-b-",
            null,
            "aaaaaaaaaaaaaaaaaaaaa",
        };

        for (String input : invalidCases) {
            String displayName = "отклонение(\"" + input + "\") -> IllegalArgumentException";
            try {
                CourseCode.normalize(input);
                System.out.println("[FAIL] " + displayName + " -> ожидалось исключение");
                failed++;
            } catch (IllegalArgumentException e) {
                System.out.println("[PASS] " + displayName);
                passed++;
            } catch (Exception e) {
                System.out.println("[FAIL] " + displayName + " -> неверный тип: " + e.getClass().getSimpleName());
                failed++;
            }
        }

        System.out.println("\nИтого: пройдено " + passed + ", провалено " + failed );
    }
}
