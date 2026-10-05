public abstract class AbstractNotificationSender {
    public final void send(String recipient, String message) {
        if (recipient == null || recipient.isEmpty()) {
            System.out.println("Ошибка: пустой получатель");
            return;
        }
        doSend(recipient, message);
    }

    protected abstract void doSend(String recipient, String message);
}