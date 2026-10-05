public class Counter {
    private static int globalCount = 0;
    private int value;

    public Counter() {
        globalCount++;
        this.value = 0;
    }

    public void increment() {
        value++;
    }

    public int getValue() { return value; }

    public static int getGlobalCount() { return globalCount; }

    public String toString() {
        return "Counter[value=" + value + ", created at " + System.currentTimeMillis() + "]";
    }
}
