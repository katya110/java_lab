public class Calculator {
    public static int divide(int a, int b) {
        try {
            System.out.println("  [try] деление");
            return a / b;
        } catch (ArithmeticException e) {
            System.out.println("  [catch] поймано: " + e.getMessage());
            return -1;
        } finally {
            System.out.println("  [finally] всегда выполняется");
        }
    }

    public static int parse(String s) {
        try {
            System.out.println("  [try] парсинг");
            return Integer.parseInt(s);
        } finally {
            System.out.println("  [finally] очистка");
        }
    }

    public static int hiddenException() {
        try {
            System.out.println("  [try] бросаем исключение");
            throw new RuntimeException("ошибка в try");
        } finally {
            System.out.println("  [finally] возвращаем 42");
            return 42;
        }
    }
}
