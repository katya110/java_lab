public class Main {
    public static void main(String[] args) {
        NotificationSender emailSender = new EmailSender();

        System.out.println("Порядок 1: MetricsSender обернут в LoggingSender");
        NotificationSender order1 = new LoggingSender(new MetricsSender(emailSender));
        order1.send("Сообщение 1");

        System.out.println();

        System.out.println("Порядок 2: LoggingSender обернут в MetricsSender");
        NotificationSender order2 = new MetricsSender(new LoggingSender(emailSender));
        order2.send("Сообщение 2");
    }
}
