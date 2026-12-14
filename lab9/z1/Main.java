import java.util.ArrayList;
import java.util.List;

public class Main {
    private static final int THREADS = 8;
    private static final int INCREMENTS_PER_THREAD = 10_000;
    private static final int RUNS = 5;

    private static int runUnsafeOnce() throws InterruptedException {
        UnsafeCounter counter = new UnsafeCounter();
        List<Thread> workers = new ArrayList<>();

        for (int i = 0; i < THREADS; i++) {
            Thread t = new Thread(() -> {
                for (int j = 0; j < INCREMENTS_PER_THREAD; j++) {
                    counter.increment();
                }
            });
            workers.add(t);
            t.start();
        }

        for (Thread t : workers) {
            t.join();
        }
        return counter.getValue();
    }

    private static int runSynchronizedOnce() throws InterruptedException {
        SynchronizedCounter counter = new SynchronizedCounter();
        List<Thread> workers = new ArrayList<>();

        for (int i = 0; i < THREADS; i++) {
            Thread t = new Thread(() -> {
                for (int j = 0; j < INCREMENTS_PER_THREAD; j++) {
                    counter.increment();
                }
            });
            workers.add(t);
            t.start();
        }

        for (Thread t : workers) {
            t.join();
        }
        return counter.getValue();
    }

    public static void main(String[] args) throws InterruptedException {
        int expected = THREADS * INCREMENTS_PER_THREAD;
        System.out.println("ожидаемое значение: " + expected);

        System.out.println("\nнебезопасный счётчик (несколько запусков):");
        for (int run = 1; run <= RUNS; run++) {
            int actual = runUnsafeOnce();
            System.out.println("  запуск " + run + ": получено " + actual + ", потеряно " + (expected - actual));
        }

        System.out.println("\nсинхронизированный счётчик (несколько запусков):");
        for (int run = 1; run <= RUNS; run++) {
            int actual = runSynchronizedOnce();
            System.out.println("  запуск " + run + ": получено " + actual + ", потеряно " + (expected - actual));
        }
    }
}
