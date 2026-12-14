public class ConsoleSender extends NotificationSender {
    @Override
    public void send(Object message) {
        System.out.println("Консольный отправитель (Object): " + message);
    }
}
