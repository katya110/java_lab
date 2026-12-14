public class PushHandler implements NotificationHandler {
    @Override
    public void send(String recipient, String message) {
        System.out.println("Push-уведомление -> девайс " + recipient + ": " + message);
    }
}
