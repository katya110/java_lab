public class EmailHandler implements NotificationHandler {
    private final String smtpServer;

    public EmailHandler(String smtpServer) {
        this.smtpServer = smtpServer;
    }

    @Override
    public void send(String recipient, String message) {
        System.out.println("Email через [" + smtpServer + "] -> " + recipient + ": " + message);
    }
}
