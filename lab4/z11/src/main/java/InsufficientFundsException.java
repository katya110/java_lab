public class InsufficientFundsException extends RuntimeException {
    private final int requested;
    private final int available;

    public InsufficientFundsException(int requested, int available) {
        super("Недостаточно средств. Запрошено: " + requested + ", доступно: " + available);
        this.requested = requested;
        this.available = available;
    }

    public int getRequested() { return requested; }
    public int getAvailable() { return available; }
}
