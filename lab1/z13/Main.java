public class Main {
    public static void main(String[] args) {
        System.out.println("1) плохой вариант: switch по строке");
        BadNotifier bad = new BadNotifier();
        bad.send("email", "user@mail.com", "привет");
        bad.send("sms", "+79001234567", "код 1234");
        bad.send("push", "device-1", "новое сообщение");

        System.out.println("\n2) хороший вариант: полиморфизм");
        Notifier[] notifiers = {
            new EmailNotifier(),
            new SmsNotifier(),
            new PushNotifier()
        };
        for (Notifier n : notifiers) {
            n.send("user-1", "тест");
        }
    }
}