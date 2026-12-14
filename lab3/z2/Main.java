public class Main {
    public static void main(String[] args) {
        NotificationSender baseRefEmail = new EmailSender();
        EmailSender concreteRefEmail = new EmailSender();
        NotificationSender baseRefConsole = new ConsoleSender();
        
        String strMsg = "Текстовое сообщение";
        Object objMsg = "Объектное сообщение";
        
        baseRefEmail.send(strMsg);
        concreteRefEmail.send(strMsg);
        concreteRefEmail.send(objMsg);
        baseRefConsole.send(strMsg);
    }
}
