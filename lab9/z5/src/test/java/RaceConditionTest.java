import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import java.util.concurrent.*;
import static org.junit.jupiter.api.Assertions.*;

@Timeout(5)
public class RaceConditionTest {
    private ExecutorService executor;

    @AfterEach
    void shutdownExecutor() {
        if (executor != null) {
            executor.shutdownNow();
        }
    }

    @Test
    void latchControlsStartAndRevealsRace() throws Exception {
        int threads = 20;
        int ops = 1000;
        int[] sharedCounter = {0};

        CountDownLatch startGate = new CountDownLatch(1);
        CountDownLatch doneGate = new CountDownLatch(threads);

        executor = Executors.newFixedThreadPool(threads);

        for (int i = 0; i < threads; i++) {
            executor.submit(() -> {
                try {
                    startGate.await();
                    for (int j = 0; j < ops; j++) {
                        sharedCounter[0]++;
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    doneGate.countDown();
                }
            });
        }

        startGate.countDown();
        doneGate.await();

        int expected = threads * ops;
        System.out.println("Ожидалось инкрементов: " + expected);
        System.out.println("Фактически выполнено: " + sharedCounter[0]);
        System.out.println("Потеряно из-за гонки: " + (expected - sharedCounter[0]));
        
        assertTrue(sharedCounter[0] <= expected, "Счетчик не может быть больше ожидаемого");
    }
}
