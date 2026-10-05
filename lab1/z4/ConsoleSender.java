public class ConsoleSender extends AbstractNotificationSender {
    @Override
    protected void doSend(String recipient, String message) {
        System.out.println("Консоль для " + recipient + ": " + message);
    }
}