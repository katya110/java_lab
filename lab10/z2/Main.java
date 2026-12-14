import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {

    record Course(int id, String title, int credits) {}

    record User(int id, String name) {}

    record Enrollment(int userId, int courseId, String status) {}

    public static void main(String[] args) {
        demonstrateDefaultPoolChain();
        demonstrateCustomExecutorChain();
        demonstrateComposeVsApply();
    }

    private static void demonstrateDefaultPoolChain() {
        System.out.println("Цепочка на общем ForkJoinPool.commonPool");
        System.out.println("[main] Старт цепочки в потоке: " + Thread.currentThread().getName());

        CompletableFuture<Void> future = CompletableFuture.supplyAsync(() -> {
            pause(150);
            System.out.println("[supplyAsync] Курс загружен в потоке: " + Thread.currentThread().getName());
            return new Course(101, "Многопоточность и параллелизм в Java", 4);
        }).thenApply(course -> {
            System.out.println("[thenApply] Форматирование карточки в потоке: " + Thread.currentThread().getName());
            return "Курс #" + course.id() + ": " + course.title() + " (" + course.credits() + " ЗЕ)";
        }).thenAccept(card -> {
            System.out.println("[thenAccept] Вывод карточки в потоке: " + Thread.currentThread().getName());
            System.out.println("Карточка: " + card);
        });

        future.join();
        System.out.println("[main] Цепочка завершена, управление в потоке: " + Thread.currentThread().getName());
        System.out.println();
    }

    private static void demonstrateCustomExecutorChain() {
        System.out.println("Цепочка на выделенном ExecutorService");
        System.out.println("[main] Старт цепочки в потоке: " + Thread.currentThread().getName());

        AtomicInteger threadCounter = new AtomicInteger(1);
        ThreadFactory threadFactory = runnable -> new Thread(runnable, "course-worker-" + threadCounter.getAndIncrement());

        ExecutorService customExecutor = Executors.newFixedThreadPool(2, threadFactory);
        try {
            CompletableFuture<Void> future = CompletableFuture.supplyAsync(() -> {
                pause(150);
                System.out.println("[supplyAsync] Курс загружен в потоке: " + Thread.currentThread().getName());
                return new Course(102, "Распределённые системы", 5);
            }, customExecutor).thenApply(course -> {
                System.out.println("[thenApply] Форматирование карточки в потоке: " + Thread.currentThread().getName());
                return "Курс #" + course.id() + ": " + course.title() + " (" + course.credits() + " ЗЕ)";
            }).thenAccept(card -> {
                System.out.println("[thenAccept] Вывод карточки в потоке: " + Thread.currentThread().getName());
                System.out.println("Карточка: " + card);
            });

            future.join();
        } finally {
            shutdownPool(customExecutor);
        }

        System.out.println("[main] Цепочка на выделенном пуле завершена, управление в потоке: " + Thread.currentThread().getName());
        System.out.println();
    }

    private static void demonstrateComposeVsApply() {
        System.out.println("Асинхронные зависимости: thenApply против thenCompose");
        System.out.println("[main] Старт проверки зависимостей в потоке: " + Thread.currentThread().getName());

        AtomicInteger threadCounter = new AtomicInteger(1);
        ThreadFactory threadFactory = runnable -> new Thread(runnable, "enrollment-worker-" + threadCounter.getAndIncrement());

        ExecutorService executor = Executors.newFixedThreadPool(2, threadFactory);
        try {
            System.out.println("Вложенный CompletableFuture через thenApply");
            CompletableFuture<CompletableFuture<List<Enrollment>>> nestedFuture = loadUserAsync(1, executor)
                    .thenApply(user -> loadEnrollmentsAsync(user, executor));

            CompletableFuture<List<Enrollment>> innerFuture = nestedFuture.join();
            List<Enrollment> nestedEnrollments = innerFuture.join();
            System.out.println("Вложенный результат после двойного join(): " + nestedEnrollments);

            System.out.println();
            System.out.println("Плоский CompletableFuture через thenCompose");
            CompletableFuture<List<Enrollment>> flatFuture = loadUserAsync(2, executor)
                    .thenCompose(user -> loadEnrollmentsAsync(user, executor));

            List<Enrollment> flatEnrollments = flatFuture.join();
            System.out.println("Плоский результат после одного join():");
            for (Enrollment enrollment : flatEnrollments) {
                System.out.println("  * Пользователь #" + enrollment.userId()
                        + " записан на курс #" + enrollment.courseId()
                        + " [Статус: " + enrollment.status() + "]");
            }
        } finally {
            shutdownPool(executor);
        }

        System.out.println();
    }

    private static CompletableFuture<User> loadUserAsync(int userId, Executor executor) {
        return CompletableFuture.supplyAsync(() -> {
            pause(100);
            System.out.println("[loadUserAsync] Пользователь загружен в потоке: " + Thread.currentThread().getName());
            return new User(userId, "Анна Смирнова");
        }, executor);
    }

    private static CompletableFuture<List<Enrollment>> loadEnrollmentsAsync(User user, Executor executor) {
        return CompletableFuture.supplyAsync(() -> {
            pause(100);
            System.out.println("[loadEnrollmentsAsync] Записи для " + user.name()
                    + " загружены в потоке: " + Thread.currentThread().getName());
            return List.of(
                    new Enrollment(user.id(), 101, "ACTIVE"),
                    new Enrollment(user.id(), 102, "COMPLETED")
            );
        }, executor);
    }

    private static void pause(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private static void shutdownPool(ExecutorService executor) {
        executor.shutdown();
        try {
            if (!executor.awaitTermination(2, TimeUnit.SECONDS)) {
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}
