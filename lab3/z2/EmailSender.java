public class EmailSender extends NotificationSender {
    @Override
    public void send(Object message) {
        System.out.println("Отправитель Email (Object): " + message);
    }

    public void send(String message) {
        System.out.println("Отправитель Email (String): " + message);
    }
}
