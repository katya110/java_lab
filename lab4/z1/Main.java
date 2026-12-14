public class Main {
    public static void main(String[] args) {
        System.out.println("Анализ stack trace:");
        try {
            methodA(0);
        } catch (ArithmeticException e) {
            System.out.println("Тип: " + e.getClass().getName());
            System.out.println("Сообщение: " + e.getMessage());
            System.out.println("Место возникновения: " + e.getStackTrace()[0]);
            System.out.println("Путь вызовов:");
            for (StackTraceElement element : e.getStackTrace()) {
                System.out.println("  " + element.toString());
            }
        }

        System.out.println();
        System.out.println("Исправленное выполнение:");
        methodA(2);
    }

    static void methodA(int divisor) {
        methodB(divisor);
    }

    static void methodB(int divisor) {
        methodC(divisor);
    }

    static void methodC(int divisor) {
        int result = 10 / divisor;
        System.out.println("Результат деления: " + result);
    }
}
