public class Main {
    public static void main(String[] args) throws InterruptedException {
        int queueCapacity = 4;
        int producers = 3;
        int consumers = Runtime.getRuntime().availableProcessors();
        int requestsPerProducer = 6;

        System.out.println("параметры запуска: producers=" + producers
                + ", consumers=" + consumers
                + ", заявок на producer=" + requestsPerProducer
                + ", ёмкость очереди=" + queueCapacity);
        System.out.println("ожидаемо всего заявок: " + (producers * requestsPerProducer) + "\n");

        RequestPipeline pipeline = new RequestPipeline(
                queueCapacity,
                producers,
                consumers,
                requestsPerProducer
        );

        pipeline.runPipeline();

        System.out.println("\nитоговая сводка:");
        System.out.println("  - сформировано заявок: " + pipeline.getProducedTotal());
        System.out.println("  - обработано заявок: " + pipeline.getProcessedTotal());
        System.out.println("  - осталось в очереди: " + pipeline.getRemainingQueueSize());
        System.out.println("  - максимальный размер очереди за время работы: " + pipeline.getMaxObservedQueueSize() + "/" + queueCapacity);
        System.out.println("  - фиксаций заполненной очереди при put (backpressure): " + pipeline.getBackpressureWaits());
    }
}
