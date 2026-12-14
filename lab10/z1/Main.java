import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class Main {

    static class ManagedResource implements AutoCloseable {
        private final String name;

        public ManagedResource(String name) {
            this.name = name;
            System.out.println("Ресурс " + name + " открыт.");
        }

        public void doWork() {
            System.out.println("Ресурс " + name + " выполняет работу.");
        }

        @Override
        public void close() {
            System.out.println("Ресурс " + name + " закрыт.");
        }
    }

    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(2);
        try {
            demonstrateRunnableAndCallable(executor);
            demonstrateTimeoutsAndExceptions(executor);
            demonstrateCancellationAndInterruption(executor);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            shutdownPool(executor);
        }
    }

    private static void demonstrateRunnableAndCallable(ExecutorService executor)
            throws ExecutionException, InterruptedException {
        System.out.println("Сравнение Runnable и Callable");

        Runnable runnableTask = () -> System.out.println(
                "[Runnable] Выполнение задачи без возвращаемого значения."
        );
        Future<?> runnableFuture = executor.submit(runnableTask);
        Object runnableResult = runnableFuture.get();
        System.out.println("[Runnable] Результат Future.get(): " + runnableResult);

        Callable<Integer> callableTask = () -> {
            System.out.println("[Callable] Выполнение задачи с возвратом значения и checked-исключением.");
            if (System.nanoTime() < 0) {
                throw new IOException("Имитация проверяемого исключения");
            }
            return 42;
        };
        Future<Integer> callableFuture = executor.submit(callableTask);
        Integer callableResult = callableFuture.get();
        System.out.println("[Callable] Результат Future.get(): " + callableResult);
        System.out.println();
    }

    private static void demonstrateTimeoutsAndExceptions(ExecutorService executor) {
        System.out.println("Future.get с таймаутом: TimeoutException против ExecutionException");

        Callable<String> failingTask = () -> {
            throw new IOException("Имитация ошибки чтения с диска");
        };
        Future<String> failingFuture = executor.submit(failingTask);
        try {
            failingFuture.get(500, TimeUnit.MILLISECONDS);
        } catch (TimeoutException e) {
            System.out.println("Превышено время ожидания задачи.");
        } catch (ExecutionException e) {
            System.out.println("Пойман ExecutionException: " + e.getMessage());
            System.out.println("Причина: " + e.getCause().getClass().getName() + " - " + e.getCause().getMessage());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        Callable<String> longTask = () -> {
            Thread.sleep(1000);
            return "Задача выполнена";
        };
        Future<String> longFuture = executor.submit(longTask);
        try {
            longFuture.get(200, TimeUnit.MILLISECONDS);
        } catch (TimeoutException e) {
            System.out.println("Пойман TimeoutException: задача превысила лимит 200 мс.");
            boolean cancelled = longFuture.cancel(true);
            System.out.println("Задача отменена через cancel(true): " + cancelled);
            System.out.println("Повторный вызов get() без нового бюджета времени не выполняется.");
        } catch (ExecutionException e) {
            System.out.println("Задача завершилась ошибкой: " + e.getMessage());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println();
    }

    private static void demonstrateCancellationAndInterruption(ExecutorService executor)
            throws InterruptedException {
        System.out.println("Отмена cancel(true), прерывание, восстановление флага и освобождение ресурсов");

        Runnable cancellableTask = () -> {
            try (ManagedResource resource = new ManagedResource("DBConnection")) {
                while (!Thread.currentThread().isInterrupted()) {
                    resource.doWork();
                    try {
                        Thread.sleep(100);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        System.out.println("[Задача] Пойман InterruptedException. Флаг прерывания восстановлен: "
                                + Thread.currentThread().isInterrupted());
                        break;
                    }
                }
            }
        };

        Future<?> future = executor.submit(cancellableTask);
        Thread.sleep(250);

        System.out.println("[Main] Запрос отмены через future.cancel(true)...");
        boolean cancelResult = future.cancel(true);
        System.out.println("[Main] Результат cancel(true): " + cancelResult);
        System.out.println("[Main] future.isCancelled(): " + future.isCancelled());

        Thread.sleep(100);
        System.out.println();
    }

    private static void shutdownPool(ExecutorService executor) {
        System.out.println("Завершение работы ExecutorService");
        executor.shutdown();
        try {
            if (!executor.awaitTermination(2, TimeUnit.SECONDS)) {
                System.out.println("Пул не завершился вовремя, принудительная остановка...");
                executor.shutdownNow();
            } else {
                System.out.println("ExecutorService завершил работу штатно.");
            }
        } catch (InterruptedException e) {
            System.out.println("Ожидание завершения прервано, принудительная остановка...");
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}
