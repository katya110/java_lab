public class Main {
    public static void main(String[] args) {
        System.out.println("Сценарий 1: Успешное выполнение");
        try (MyResource r1 = new MyResource("A", false)) {
            r1.use(false);
        }

        System.out.println();
        System.out.println("Сценарий 2: Исключение во время работы");
        try {
            try (MyResource r2 = new MyResource("B", false)) {
                r2.use(true);
            }
        } catch (Exception e) {
            System.out.println("Перехвачено: " + e.getMessage());
        }

        System.out.println();
        System.out.println("Сценарий 3: Исключение в работе + Исключение при закрытии (Suppressed)");
        try {
            try (MyResource r3 = new MyResource("C", true)) {
                r3.use(true);
            }
        } catch (Exception e) {
            System.out.println("Основное исключение: " + e.getMessage());
            Throwable[] suppressed = e.getSuppressed();
            for (Throwable t : suppressed) {
                System.out.println("Подавленное исключение (Suppressed): " + t.getMessage());
            }
        }
    }
}
