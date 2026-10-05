public class EmailSender extends AbstractNotificationSender {
    @Override
    protected void doSend(String recipient, String message) {
        System.out.println("Email для " + recipient + ": " + message);
    }
}