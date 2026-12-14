public class EmailSender extends AbstractNotificationSender {
    @Override
    protected void doSend(String address, String message) {
        System.out.println("Отправка email на " + address + ": " + message);
    }
}
