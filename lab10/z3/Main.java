import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {

    record Course(int id, String title, int credits) {}

    record LoadError(int courseId, String message) {}

    record LoadOutcome(int courseId, Course course, LoadError error) {}

    record PartialResult(List<Course> courses, List<LoadError> errors) {}

    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(4);
        try {
            demonstrateAllOfOrderAndTyping(executor);
            demonstrateFailFastPolicy(executor);
            demonstratePartialResultPolicy(executor);
        } finally {
            shutdownPool(executor);
        }
    }

    private static void demonstrateAllOfOrderAndTyping(ExecutorService executor) {
        System.out.println("allOf с сохранением порядка и строгой типизацией");
        List<Integer> ids = List.of(101, 102, 103, 104);
        System.out.println("Запрошенные ID курсов в исходном порядке: " + ids);

        List<CompletableFuture<Course>> futures = ids.stream()
                .map(id -> loadCourseAsync(id, executor))
                .toList();

        CompletableFuture<List<Course>> allCoursesFuture = CompletableFuture
                .allOf(futures.toArray(CompletableFuture[]::new))
                .thenApply(v -> futures.stream().map(CompletableFuture::join).toList());

        List<Course> courses = allCoursesFuture.join();
        System.out.println("Все курсы загружены в исходном порядке:");
        for (Course course : courses) {
            System.out.println("  * Курс #" + course.id() + ": " + course.title() + " (" + course.credits() + " ЗЕ)");
        }
        System.out.println();
    }

    private static void demonstrateFailFastPolicy(ExecutorService executor) {
        System.out.println("Политика 1: fail-fast по смыслу при первой ошибке");
        List<Integer> ids = List.of(105, 404, 101);
        System.out.println("Запрошенные ID курсов (включая долгий 105 и ошибочный 404): " + ids);

        long start = System.nanoTime();
        CompletableFuture<List<Course>> failFastFuture = loadFailFast(ids, executor);

        try {
            failFastFuture.join();
        } catch (Exception e) {
            long durationMillis = (System.nanoTime() - start) / 1_000_000;
            Throwable rootCause = unwrap(e);
            System.out.println("Fail-fast сработал за " + durationMillis + " мс");
            System.out.println("Исключение: " + rootCause.getClass().getSimpleName() + " - " + rootCause.getMessage());
            System.out.println("Ожидание долгого курса 105 (800 мс) не затягивало ответ");
        }
        pause(800);
        System.out.println();
    }

    private static void demonstratePartialResultPolicy(ExecutorService executor) {
        System.out.println("Политика 2: частичный результат с перечнем ошибок");
        List<Integer> ids = List.of(101, 404, 102, 500, 103);
        System.out.println("Запрошенные ID курсов: " + ids);

        PartialResult partialResult = loadPartial(ids, executor).join();

        System.out.println("Успешно загруженные курсы (" + partialResult.courses().size() + "):");
        for (Course course : partialResult.courses()) {
            System.out.println("  * Курс #" + course.id() + ": " + course.title() + " (" + course.credits() + " ЗЕ)");
        }

        System.out.println("Ошибки загрузки (" + partialResult.errors().size() + "):");
        for (LoadError error : partialResult.errors()) {
            System.out.println("  * Ошибка для курса #" + error.courseId() + ": " + error.message());
        }
        System.out.println();
    }

    private static CompletableFuture<List<Course>> loadFailFast(List<Integer> courseIds, Executor executor) {
        CompletableFuture<List<Course>> result = new CompletableFuture<>();
        List<CompletableFuture<Course>> futures = courseIds.stream()
                .map(id -> loadCourseAsync(id, executor))
                .toList();

        for (CompletableFuture<Course> future : futures) {
            future.whenComplete((course, ex) -> {
                if (ex != null) {
                    result.completeExceptionally(unwrap(ex));
                    for (CompletableFuture<Course> f : futures) {
                        f.cancel(true);
                    }
                }
            });
        }

        CompletableFuture.allOf(futures.toArray(CompletableFuture[]::new))
                .thenRun(() -> {
                    if (!result.isDone()) {
                        result.complete(futures.stream().map(CompletableFuture::join).toList());
                    }
                });

        return result;
    }

    private static CompletableFuture<PartialResult> loadPartial(List<Integer> courseIds, Executor executor) {
        List<CompletableFuture<LoadOutcome>> outcomeFutures = courseIds.stream()
                .map(id -> loadCourseAsync(id, executor).handle((course, ex) -> {
                    if (ex != null) {
                        Throwable root = unwrap(ex);
                        return new LoadOutcome(id, null, new LoadError(id, root.getMessage()));
                    }
                    return new LoadOutcome(id, course, null);
                }))
                .toList();

        return CompletableFuture.allOf(outcomeFutures.toArray(CompletableFuture[]::new))
                .thenApply(v -> {
                    List<Course> successfulCourses = new ArrayList<>();
                    List<LoadError> errors = new ArrayList<>();
                    for (CompletableFuture<LoadOutcome> future : outcomeFutures) {
                        LoadOutcome outcome = future.join();
                        if (outcome.course() != null) {
                            successfulCourses.add(outcome.course());
                        } else if (outcome.error() != null) {
                            errors.add(outcome.error());
                        }
                    }
                    return new PartialResult(successfulCourses, errors);
                });
    }

    private static CompletableFuture<Course> loadCourseAsync(int courseId, Executor executor) {
        return CompletableFuture.supplyAsync(() -> {
            if (courseId == 404) {
                pause(80);
                System.out.println("[loadCourseAsync] Ошибка загрузки курса #" + courseId);
                throw new RuntimeException("Курс 404 не найден");
            }
            if (courseId == 500) {
                pause(80);
                System.out.println("[loadCourseAsync] Ошибка загрузки курса #" + courseId);
                throw new RuntimeException("Сервис недоступен для курса 500");
            }

            int delay = switch (courseId) {
                case 101 -> 300;
                case 102 -> 60;
                case 103 -> 200;
                case 104 -> 100;
                case 105 -> 800;
                default -> 150;
            };

            pause(delay);
            System.out.println("[loadCourseAsync] Успешно загружен курс #" + courseId + " за " + delay + " мс");
            return new Course(courseId, "Курс " + courseId, 3 + (courseId % 3));
        }, executor);
    }

    private static Throwable unwrap(Throwable ex) {
        if (ex instanceof CompletionException && ex.getCause() != null) {
            return ex.getCause();
        }
        return ex;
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
