public class SynchronizedCounter {
    private final Object lock = new Object();
    private int value = 0;

    public void increment() {
        synchronized (lock) {
            value++;
        }
    }

    public synchronized void incrementByMethod() {
        value++;
    }

    public int getValue() {
        synchronized (lock) {
            return value;
        }
    }
}
