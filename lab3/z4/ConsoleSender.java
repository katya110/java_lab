public class ConsoleSender extends AbstractNotificationSender {
    @Override
    protected void doSend(String address, String message) {
        System.out.println("Вывод в консоль для " + address + ": " + message);
    }
}
