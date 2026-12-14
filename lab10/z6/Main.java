import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class Main {

    record Deadline(long deadlineNanos) {
        public static Deadline afterMillis(long millis) {
            return new Deadline(System.nanoTime() + TimeUnit.MILLISECONDS.toNanos(millis));
        }

        public long remainingNanos() {
            return deadlineNanos - System.nanoTime();
        }

        public long remainingMillis() {
            return TimeUnit.NANOSECONDS.toMillis(Math.max(0L, remainingNanos()));
        }
    }

    record StageConfig(long profileMs, long catalogMs, long reportMs, boolean failProfile) {}

    record DashboardReport(String profile, String catalog, String summary) {}

    public static void main(String[] args) {
        runPipeline("Сценарий 1: укладываемся в общий дедлайн", 700L, new StageConfig(120, 180, 200, false));
        runPipeline("Сценарий 2: исчерпан дедлайн на второй стадии", 300L, new StageConfig(100, 160, 500, false));
        runPipeline("Сценарий 3: ошибка на первой стадии с отменой соседних задач", 700L, new StageConfig(80, 500, 200, true));
    }

    private static void runPipeline(String scenarioName, long budgetMs, StageConfig config) {
        System.out.println("Запуск: " + scenarioName);
        System.out.println("Общий бюджет времени: " + budgetMs + " мс");

        long overallStart = System.nanoTime();
        Deadline deadline = Deadline.afterMillis(budgetMs);
        ExecutorService executor = Executors.newFixedThreadPool(3);
        List<Future<?>> activeFutures = new ArrayList<>();

        try {
            System.out.println("[Конвейер] Остаток бюджета перед стадией 1: " + deadline.remainingMillis() + " мс");
            requireRemainingNanos(deadline);

            Future<String> profileFuture = executor.submit(() -> simulateStep("Профиль", config.profileMs(), config.failProfile()));
            Future<String> catalogFuture = executor.submit(() -> simulateStep("Каталог", config.catalogMs(), false));
            activeFutures.add(profileFuture);
            activeFutures.add(catalogFuture);

            String profile = awaitWithDeadline(profileFuture, deadline);
            String catalog = awaitWithDeadline(catalogFuture, deadline);

            System.out.println("[Конвейер] Стадия 1 завершена");
            System.out.println("[Конвейер] Остаток бюджета перед стадией 2: " + deadline.remainingMillis() + " мс");
            requireRemainingNanos(deadline);

            Future<String> reportFuture = executor.submit(() -> simulateStep("Отчёт", config.reportMs(), false));
            activeFutures.add(reportFuture);

            String summary = awaitWithDeadline(reportFuture, deadline);
            System.out.println("[Конвейер] Стадия 2 завершена");

            DashboardReport report = new DashboardReport(profile, catalog, summary);
            System.out.println("[Конвейер] Итоговый результат: " + report);

        } catch (TimeoutException e) {
            System.out.println("[Конвейер] Превышен общий дедлайн: " + e.getMessage());
        } catch (ExecutionException e) {
            Throwable root = e.getCause() != null ? e.getCause() : e;
            System.out.println("[Конвейер] Ошибка подзадачи: " + root.getClass().getSimpleName() + " - " + root.getMessage());
        } catch (Exception e) {
            System.out.println("[Конвейер] Выполнение прервано или завершилось с ошибкой: " + e.getMessage());
        } finally {
            for (Future<?> f : activeFutures) {
                if (!f.isDone()) {
                    f.cancel(true);
                }
            }
            executor.shutdown();
            try {
                if (!executor.awaitTermination(5, TimeUnit.SECONDS)) {
                    executor.shutdownNow();
                }
            } catch (InterruptedException e) {
                executor.shutdownNow();
                Thread.currentThread().interrupt();
            }
            System.out.println("[Конвейер] Все активные подзадачи отменены и дожданы перед выходом.");
        }

        long totalElapsed = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - overallStart);
        System.out.println("Фактическое время: " + totalElapsed + " мс (бюджет был: " + budgetMs + " мс)");
        System.out.println();
    }

    private static String simulateStep(String taskName, long durationMs, boolean shouldFail) throws Exception {
        System.out.println("  [" + taskName + "] Старт (длительность: " + durationMs + " мс)");
        try {
            Thread.sleep(durationMs);
            if (shouldFail) {
                System.out.println("  [" + taskName + "] Имитация ошибки");
                throw new IllegalStateException("Сбой в задаче " + taskName);
            }
            return taskName + " готов";
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("  [" + taskName + "] Получен сигнал отмены, освобождение ресурсов");
            throw e;
        } finally {
            System.out.println("  [" + taskName + "] Завершена");
        }
    }

    private static <T> T awaitWithDeadline(Future<T> future, Deadline deadline) throws Exception {
        long remainingNanos = deadline.remainingNanos();
        if (remainingNanos <= 0L) {
            throw new TimeoutException("Дедлайн истёк до завершения задачи");
        }
        return future.get(remainingNanos, TimeUnit.NANOSECONDS);
    }

    private static long requireRemainingNanos(Deadline deadline) throws TimeoutException {
        long remaining = deadline.remainingNanos();
        if (remaining <= 0L) {
            throw new TimeoutException("Дедлайн истёк до начала стадии");
        }
        return remaining;
    }
}
