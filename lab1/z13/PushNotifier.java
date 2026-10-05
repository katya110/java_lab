public class PushNotifier implements Notifier {
    @Override
    public void send(String to, String text) {
        System.out.println("отправка push на " + to + ": " + text);
    }
}