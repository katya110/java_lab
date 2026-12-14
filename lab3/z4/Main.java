public class Main {
    public static void main(String[] args) {
        AbstractNotificationSender emailSender = new EmailSender();
        AbstractNotificationSender consoleSender = new ConsoleSender();
        
        emailSender.send("student@sibguti.ru", "Уведомление о практике");
        consoleSender.send("admin", "Лог системы");
        
        try {
            emailSender.send("", "Текст без адреса");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
