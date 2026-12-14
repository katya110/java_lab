public class Main {
    public static void main(String[] args) {
        System.out.println("Сценарий 1: return внутри try");
        System.out.println("Результат метода: " + testReturnInTry());

        System.out.println("\nСценарий 2: return внутри catch");
        System.out.println("Результат метода: " + testReturnInCatch());

        System.out.println("\nСценарий 3: throw внутри catch");
        try {
            testThrowInCatch();
        } catch (RuntimeException e) {
            System.out.println("Результат метода: проброшено исключение [" + e.getMessage() + "]");
        }
    }

    static String testReturnInTry() {
        try {
            System.out.println("  1. Выполнение try");
            return "Значение из try";
        } finally {
            System.out.println("  2. Выполнение finally (до фактического возврата)");
        }
    }

    static String testReturnInCatch() {
        try {
            System.out.println("  1. Выполнение try (генерация ошибки)");
            throw new RuntimeException("Ошибка в try");
        } catch (RuntimeException e) {
            System.out.println("  2. Выполнение catch");
            return "Значение из catch";
        } finally {
            System.out.println("  3. Выполнение finally (до фактического возврата)");
        }
    }

    static void testThrowInCatch() {
        try {
            System.out.println("  1. Выполнение try (генерация ошибки)");
            throw new RuntimeException("Ошибка в try");
        } catch (RuntimeException e) {
            System.out.println("  2. Выполнение catch (проброс новой ошибки)");
            throw new RuntimeException("Новая ошибка из catch");
        } finally {
            System.out.println("  3. Выполнение finally (до вылета исключения наружу)");
        }
    }
}
