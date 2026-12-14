import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {

    public static void main(String[] args) {
        demonstrateStarvationOnSharedSmallPool();
        demonstrateSeparatedExecutorsAndVirtualThreads();
    }

    private static void demonstrateStarvationOnSharedSmallPool() {
        System.out.println("Демонстрация starvation при общем тесном пуле");
        int poolSize = 2;
        int totalTasks = 6;
        ThreadFactory factory = namedFactory("starved-pool");

        ExecutorService sharedPool = Executors.newFixedThreadPool(poolSize, factory);
        try {
            long startNanos = System.nanoTime();
            List<Callable<String>> tasks = new ArrayList<>();
            for (int i = 1; i <= totalTasks; i++) {
                final int id = i;
                tasks.add(() -> {
                    long t0 = System.nanoTime();
                    simulateBlockingIo(250);
                    long cpuResult = computeCpuWork(200_000 + id);
                    long elapsedMs = (System.nanoTime() - t0) / 1_000_000;
                    return "Задача #" + id + " в потоке " + Thread.currentThread().getName()
                            + " выполнена за " + elapsedMs + " мс (контроль=" + (cpuResult & 1023) + ")";
                });
            }

            List<Future<String>> futures = sharedPool.invokeAll(tasks);
            for (Future<String> future : futures) {
                System.out.println("  * " + future.get());
            }
            long totalMs = (System.nanoTime() - startNanos) / 1_000_000;
            System.out.println("Общее время при общем пуле из " + poolSize + " потоков: " + totalMs + " мс");
        } catch (Exception e) {
            System.out.println("Ошибка в сценарии starvation: " + e.getMessage());
        } finally {
            shutdownPool(sharedPool);
        }
        System.out.println();
    }

    private static void demonstrateSeparatedExecutorsAndVirtualThreads() {
        System.out.println("Разделение CPU-пула и virtual-thread-per-task executor для blocking I/O");
        int cpuThreads = Math.max(2, Runtime.getRuntime().availableProcessors());
        ThreadFactory cpuFactory = namedFactory("cpu-pool");
        ThreadFactory ioVirtualFactory = Thread.ofVirtual().name("io-vt-", 1).factory();

        ExecutorService cpuPool = Executors.newFixedThreadPool(cpuThreads, cpuFactory);
        ExecutorService ioExecutor = Executors.newThreadPerTaskExecutor(ioVirtualFactory);

        try {
            long startNanos = System.nanoTime();
            List<Future<String>> results = new ArrayList<>();

            for (int i = 1; i <= 8; i++) {
                final int taskId = i;
                Future<String> f = ioExecutor.submit(() -> {
                    String ioPayload = fetchRemoteCourseData(taskId);
                    Future<Long> cpuFuture = cpuPool.submit(() -> computeScore(taskId, ioPayload));
                    long score = cpuFuture.get();
                    return "Заявка #" + taskId + " [IO поток: " + Thread.currentThread()
                            + "] -> балл=" + score + " (" + ioPayload + ")";
                });
                results.add(f);
            }

            for (Future<String> f : results) {
                try {
                    System.out.println("  * " + f.get(5, TimeUnit.SECONDS));
                } catch (Exception e) {
                    Throwable cause = e.getCause() != null ? e.getCause() : e;
                    System.out.println("  * Ошибка обработки заявки: " + cause.getMessage());
                }
            }

            long totalMs = (System.nanoTime() - startNanos) / 1_000_000;
            System.out.println("Общее время при разделении исполнителей и virtual threads: " + totalMs + " мс");
        } finally {
            shutdownPool(ioExecutor);
            shutdownPool(cpuPool);
        }
        System.out.println();
    }

    private static String fetchRemoteCourseData(int taskId) throws InterruptedException {
        if (taskId == 4) {
            Thread.sleep(120);
            throw new IllegalStateException("таймаут внешнего API для заявки #" + taskId);
        }
        Thread.sleep(200);
        return "курс-" + (100 + taskId);
    }

    private static long computeScore(int taskId, String payload) {
        long hash = payload.hashCode() * 31L + taskId;
        for (int i = 0; i < 250_000; i++) {
            hash = (hash * 1103515245L + 12345L + i) ^ (hash >>> 13);
        }
        return Math.abs(hash % 10_000);
    }

    private static long computeCpuWork(int iterations) {
        long acc = 1;
        for (int i = 1; i <= iterations; i++) {
            acc = (acc * 1664525L + 1013904223L + i) ^ (acc >>> 7);
        }
        return acc;
    }

    private static void simulateBlockingIo(long millis) throws InterruptedException {
        Thread.sleep(millis);
    }

    private static ThreadFactory namedFactory(String prefix) {
        AtomicInteger counter = new AtomicInteger(1);
        return runnable -> new Thread(runnable, prefix + "-" + counter.getAndIncrement());
    }

    private static void shutdownPool(ExecutorService pool) {
        pool.shutdown();
        try {
            if (!pool.awaitTermination(3, TimeUnit.SECONDS)) {
                pool.shutdownNow();
            }
        } catch (InterruptedException e) {
            pool.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}
