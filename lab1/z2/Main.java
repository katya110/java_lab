public class Main {
    public static void main(String[] args) {
        System.out.println("override dispatch");

        NotificationSender sender1 = new EmailSender();
        sender1.send("Hello");

        NotificationSender sender2 = new ConsoleSender();
        sender2.send("Hello");

        System.out.println("overload resolution.");

        NotificationSender sender3 = new EmailSender();
        sender3.send("Message");
        sender3.send("Message", 5);
    }
}