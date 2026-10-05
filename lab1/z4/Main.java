public class Main {
    public static void main(String[] args) {
        AbstractNotificationSender email = new EmailSender();
        AbstractNotificationSender console = new ConsoleSender();

        System.out.println("1) обычная отправка");
        email.send("user@mail.com", "Привет");
        console.send("admin", "Тест");

        System.out.println("\n2) проверка пустого получателя");
        email.send("", "Должно вызвать ошибку");
        console.send(null, "Должно вызвать ошибку");
    }
}