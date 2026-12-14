import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {
    private static final int THREADS = 16;
    private static final int USERS = 5;

    public static void main(String[] args) throws InterruptedException, ExecutionException {
        SessionRegistry registry = new SessionRegistry();
        AtomicInteger actualCreations = new AtomicInteger(0);
        AtomicInteger newlyCreatedReturns = new AtomicInteger(0);

        ExecutorService pool = Executors.newFixedThreadPool(THREADS);
        List<Callable<Void>> tasks = new ArrayList<>();

        for (int i = 0; i < THREADS; i++) {
            final int workerIndex = i;
            tasks.add(() -> {
                String targetUser = "user_" + (workerIndex % USERS);
                boolean created = registry.createIfAbsent(targetUser, actualCreations);
                if (created) {
                    newlyCreatedReturns.incrementAndGet();
                }
                return null;
            });
        }

        List<Future<Void>> futures = pool.invokeAll(tasks);
        for (Future<Void> future : futures) {
            future.get();
        }
        pool.shutdown();

        System.out.println("потоков конкурентно обращалось к реестру: " + THREADS);
        System.out.println("уникальных пользователей: " + USERS);
        System.out.println("создано новых сессий (computeIfAbsent): " + actualCreations.get());
        System.out.println("активных сессий в реестре: " + registry.size());

        System.out.println("\nснимок активных сессий:");
        for (Map.Entry<String, SessionInfo> entry : registry.snapshot().entrySet()) {
            System.out.println("  - " + entry.getKey() + " -> " + entry.getValue());
        }
    }
}
