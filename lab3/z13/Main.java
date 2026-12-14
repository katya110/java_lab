import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Map<String, NotificationHandler> registry = Map.of(
            "EMAIL_PROMO", new EmailHandler("promo.mail.ru"),
            "EMAIL_SYSTEM", new EmailHandler("sys.mail.ru"),
            "PUSH_ALERT", new PushHandler()
        );

        NotificationDispatcher dispatcher = new NotificationDispatcher(registry);

        dispatcher.dispatch("EMAIL_PROMO", "student", "Скидка на обучение!");
        dispatcher.dispatch("EMAIL_SYSTEM", "admin", "Сервер перезагружен.");
        dispatcher.dispatch("PUSH_ALERT", "phone-123", "Сработала сигнализация!");
    }
}
