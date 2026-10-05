public class Main {
    public static void main(String[] args) {
        System.out.println("1) порядок: try → catch → finally");
        int r1 = Calculator.divide(10, 0);
        System.out.println("результат: " + r1);

        System.out.println("\n2) порядок: try → finally (исключение летит дальше)");
        try {
            int r2 = Calculator.parse("abc");
            System.out.println("результат: " + r2);
        } catch (NumberFormatException e) {
            System.out.println("поймано снаружи: " + e.getMessage());
        }

        System.out.println("\n3) return в finally скрывает исключение");
        int r3 = Calculator.hiddenException();
        System.out.println("результат: " + r3 + " (исключение потеряно)");
    }
}
