public class EmailNotifier implements Notifier {
    @Override
    public void send(String to, String text) {
        System.out.println("отправка email на " + to + ": " + text);
    }
}