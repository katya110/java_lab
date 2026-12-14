import java.lang.management.ManagementFactory;
import java.lang.management.ThreadMXBean;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.LongAdder;
import java.util.function.Supplier;

public class Main {

    record RunMetrics(String scenario, long elapsedMs, int peakPlatformThreads, long heapDeltaKb, long checksum) {}

    private static final int WARMUP_TASKS = 200;
    private static final int TASK_COUNT = 5_000;
    private static final int IO_WAIT_MS = 50;
    private static final int CPU_ITERATIONS = 500;

    public static void main(String[] args) {
        printEnvironmentInfo();

        measureScenario("Прогрев", () -> Executors.newFixedThreadPool(100), WARMUP_TASKS);

        List<RunMetrics> metrics = new ArrayList<>();
        metrics.add(measureScenario("Platform pool (100)", () -> Executors.newFixedThreadPool(100), TASK_COUNT));
        metrics.add(measureScenario("Platform pool (500)", () -> Executors.newFixedThreadPool(500), TASK_COUNT));
        metrics.add(measureScenario("Virtual per-task", Executors::newVirtualThreadPerTaskExecutor, TASK_COUNT));

        printResultsTable(metrics);
        comparePureCpuWork();
    }

    private static void printEnvironmentInfo() {
        System.out.println("Конфигурация окружения и эксперимента");
        System.out.println("Версия Java: " + System.getProperty("java.version"));
        System.out.println("ОС: " + System.getProperty("os.name"));
        System.out.println("Доступно ядер процессора: " + Runtime.getRuntime().availableProcessors());
        System.out.println("Задач: " + TASK_COUNT + ", ожидание I/O: " + IO_WAIT_MS + " мс, итераций CPU: " + CPU_ITERATIONS);
        System.out.println();
    }

    private static RunMetrics measureScenario(String name, Supplier<ExecutorService> executorFactory, int taskCount) {
        ThreadMXBean threadBean = ManagementFactory.getThreadMXBean();
        threadBean.resetPeakThreadCount();

        long baseHeap = usedHeapBytes();
        long startTime = System.nanoTime();
        LongAdder checksum = new LongAdder();

        int peakThreads;
        ExecutorService executor = executorFactory.get();
        try {
            for (int i = 0; i < taskCount; i++) {
                final int taskId = i;
                executor.submit(() -> checksum.add(runBlockingTask(taskId)));
            }
            peakThreads = threadBean.getPeakThreadCount();
        } finally {
            shutdownPool(executor);
        }

        long elapsedMs = (System.nanoTime() - startTime) / 1_000_000;
        long finalHeap = usedHeapBytes();
        long heapDeltaKb = (finalHeap - baseHeap) / 1024;

        return new RunMetrics(name, elapsedMs, peakThreads, heapDeltaKb, checksum.sum());
    }

    private static void printResultsTable(List<RunMetrics> metrics) {
        System.out.println("Результаты замеров (5000 задач с ожиданием 50 мс)");
        System.out.printf("%-22s | %-10s | %-22s | %-15s | %-18s%n",
                "Сценарий", "Время, мс", "Пик platform-потоков", "Дельта heap, КБ", "Контрольная сумма");
        System.out.println("-".repeat(98));

        for (RunMetrics m : metrics) {
            System.out.printf("%-22s | %-10d | %-22d | %-15d | %-18d%n",
                    m.scenario(), m.elapsedMs(), m.peakPlatformThreads(), m.heapDeltaKb(), m.checksum());
        }
        System.out.println("-".repeat(98));
        System.out.println();
    }

    private static void comparePureCpuWork() {
        int cores = Runtime.getRuntime().availableProcessors();
        int tasks = cores * 4;
        System.out.println("Проверка чистой CPU-нагрузки (" + tasks + " задач без sleep)");

        long startFixed = System.nanoTime();
        ExecutorService fixed = Executors.newFixedThreadPool(cores);
        try {
            for (int i = 0; i < tasks; i++) {
                final int id = i;
                fixed.submit(() -> performHeavyCpuWork(id));
            }
        } finally {
            shutdownPool(fixed);
        }
        long fixedMs = (System.nanoTime() - startFixed) / 1_000_000;

        long startVirtual = System.nanoTime();
        ExecutorService virtual = Executors.newVirtualThreadPerTaskExecutor();
        try {
            for (int i = 0; i < tasks; i++) {
                final int id = i;
                virtual.submit(() -> performHeavyCpuWork(id));
            }
        } finally {
            shutdownPool(virtual);
        }
        long virtualMs = (System.nanoTime() - startVirtual) / 1_000_000;

        System.out.println("Фиксированный пул platform-потоков (" + cores + " потоков): " + fixedMs + " мс");
        System.out.println("Virtual per-task executor: " + virtualMs + " мс");
        System.out.println("Вывод: virtual threads не ускоряют чистый CPU-код, так как carrier-потоки ограничены ядрами процессора.");
        System.out.println("Примечание: это учебное наблюдение поведения потоков, а не полноценный бенчмарк (например, JMH).");
        System.out.println();
    }

    private static long runBlockingTask(int taskId) {
        long pre = performSmallCpuWork(taskId);
        try {
            Thread.sleep(IO_WAIT_MS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        long post = performSmallCpuWork(taskId + 1);
        return pre + post;
    }

    private static long performSmallCpuWork(int seed) {
        long h = seed;
        for (int i = 0; i < CPU_ITERATIONS; i++) {
            h = (h * 31L + i) ^ 0x5DEECE66DL;
        }
        return h;
    }

    private static long performHeavyCpuWork(int seed) {
        long h = seed;
        for (int i = 0; i < 2_000_000; i++) {
            h = (h * 31L + i) ^ 0x5DEECE66DL;
        }
        return h;
    }

    private static long usedHeapBytes() {
        return Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
    }

    private static void shutdownPool(ExecutorService pool) {
        pool.shutdown();
        try {
            if (!pool.awaitTermination(5, TimeUnit.SECONDS)) {
                pool.shutdownNow();
            }
        } catch (InterruptedException e) {
            pool.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}
