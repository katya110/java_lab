public abstract class AbstractNotificationSender {
    public final void send(String address, String message) {
        if (address == null || address.trim().isEmpty()) {
            throw new IllegalArgumentException("Адрес не может быть пустым");
        }
        doSend(address, message);
    }

    protected abstract void doSend(String address, String message);
}
