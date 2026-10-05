public class BadNotifier {
    public void send(String type, String to, String text) {
        switch (type) {
            case "email" -> System.out.println("отправка email на " + to + ": " + text);
            case "sms" -> System.out.println("отправка sms на " + to + ": " + text);
            case "push" -> System.out.println("отправка push на " + to + ": " + text);
            default -> System.out.println("неизвестный тип: " + type);
        }
    }
}