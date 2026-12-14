public class GlobalCounter {
    private static int count = 0;

    public static void increment() {
        count++;
    }

    public static int get() {
        return count;
    }

    public static void reset() {
        count = 0;
    }
}
