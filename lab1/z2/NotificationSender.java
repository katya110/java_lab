public class NotificationSender {
    public void send(String message) {
        System.out.println("Base: " + message);
    }

    public void send(String message, int priority) {
        System.out.println("Base priority " + priority + ": " + message);
    }
}