public class MetricsSender implements NotificationSender {
    private final NotificationSender delegate;

    public MetricsSender(NotificationSender delegate) {
        this.delegate = delegate;
    }

    @Override
    public void send(String message) {
        long start = System.currentTimeMillis();
        delegate.send(message);
        long end = System.currentTimeMillis();
        System.out.println("Metrics: заняло " + (end - start) + " ms");
    }
}
