public class ConsoleSender extends NotificationSender {
    @Override
    public void send(String message) {
        System.out.println("Console: " + message);
    }
}