import java.util.Map;

public class NotificationDispatcher {
    private final Map<String, NotificationHandler> handlers;

    public NotificationDispatcher(Map<String, NotificationHandler> handlers) {
        this.handlers = handlers;
    }

    public void dispatch(String type, String recipient, String message) {
        NotificationHandler handler = handlers.get(type);
        if (handler != null) {
            handler.send(recipient, message);
        } else {
            System.out.println("Ошибка: обработчик для типа " + type + " не найден.");
        }
    }
}
