import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class RequestPipeline {
    private final BlockingQueue<ApplicationRequest> queue;
    private final int queueCapacity;
    private final int producerCount;
    private final int consumerCount;
    private final int requestsPerProducer;
    private final AtomicInteger producedTotal = new AtomicInteger(0);
    private final AtomicInteger processedTotal = new AtomicInteger(0);
    private final AtomicInteger backpressureWaits = new AtomicInteger(0);
    private final AtomicInteger maxObservedQueueSize = new AtomicInteger(0);

    public RequestPipeline(int queueCapacity, int producerCount, int consumerCount, int requestsPerProducer) {
        this.queueCapacity = queueCapacity;
        this.queue = new ArrayBlockingQueue<>(queueCapacity);
        this.producerCount = producerCount;
        this.consumerCount = consumerCount;
        this.requestsPerProducer = requestsPerProducer;
    }

    public void runPipeline() throws InterruptedException {
        ExecutorService producerPool = Executors.newFixedThreadPool(
                producerCount, new NamedThreadFactory("producer-pool"));
        ExecutorService consumerPool = Executors.newFixedThreadPool(
                consumerCount, new NamedThreadFactory("consumer-pool"));

        for (int p = 0; p < producerCount; p++) {
            final int producerId = p + 1;
            producerPool.submit(() -> {
                for (int i = 1; i <= requestsPerProducer; i++) {
                    int reqId = producerId * 100 + i;
                    ApplicationRequest req = new ApplicationRequest(reqId, "p" + producerId + "-item" + i);
                    try {
                        if (queue.remainingCapacity() == 0) {
                            backpressureWaits.incrementAndGet();
                        }
                        queue.put(req);
                        updateMaxQueueSize();
                        int count = producedTotal.incrementAndGet();
                        System.out.println("  [" + Thread.currentThread().getName() + "] добавлена " + req
                                + " (всего добавлено: " + count + ", в очереди: " + queue.size() + "/" + queueCapacity + ")");
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
            });
        }

        for (int c = 0; c < consumerCount; c++) {
            consumerPool.submit(() -> {
                while (!Thread.currentThread().isInterrupted()) {
                    try {
                        ApplicationRequest req = queue.poll(100, TimeUnit.MILLISECONDS);
                        if (req != null) {
                            processRequest(req);
                            int done = processedTotal.incrementAndGet();
                            System.out.println("  [" + Thread.currentThread().getName() + "] обработана " + req
                                    + " (всего обработано: " + done + ")");
                        } else if (producerPool.isTerminated() && queue.isEmpty()) {
                            return;
                        }
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
            });
        }

        shutdownExecutor(producerPool, 3, TimeUnit.SECONDS);

        while (!queue.isEmpty()) {
            Thread.sleep(50);
        }

        shutdownExecutor(consumerPool, 3, TimeUnit.SECONDS);
    }

    private void updateMaxQueueSize() {
        int current = queue.size();
        maxObservedQueueSize.accumulateAndGet(current, Math::max);
    }

    private void processRequest(ApplicationRequest req) {
        long acc = 0;
        for (int i = 0; i < 15_000; i++) {
            acc += (req.getId() + i) % 7;
        }
        if (acc < 0) {
            throw new IllegalStateException("unexpected state");
        }
    }

    private void shutdownExecutor(ExecutorService pool, long timeout, TimeUnit unit) {
        pool.shutdown();
        try {
            if (!pool.awaitTermination(timeout, unit)) {
                List<Runnable> dropped = pool.shutdownNow();
                System.out.println("аварийно остановлен пул, не запущено задач: " + dropped.size());
                if (!pool.awaitTermination(timeout, unit)) {
                    System.out.println("пул не завершился даже после shutdownNow");
                }
            }
        } catch (InterruptedException e) {
            pool.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }

    public int getProducedTotal() {
        return producedTotal.get();
    }

    public int getProcessedTotal() {
        return processedTotal.get();
    }

    public int getRemainingQueueSize() {
        return queue.size();
    }

    public int getBackpressureWaits() {
        return backpressureWaits.get();
    }

    public int getMaxObservedQueueSize() {
        return maxObservedQueueSize.get();
    }
}
