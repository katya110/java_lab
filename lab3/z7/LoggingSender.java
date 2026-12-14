public class LoggingSender implements NotificationSender {
    private final NotificationSender delegate;

    public LoggingSender(NotificationSender delegate) {
        this.delegate = delegate;
    }

    @Override
    public void send(String message) {
        System.out.println("Log: начало отправки");
        delegate.send(message);
        System.out.println("Log: завершение отправки");
    }
}
