public class ImportException extends Exception {
    private final int processedCount;

    public ImportException(String message, int processedCount, Throwable cause) {
        super(message, cause);
        this.processedCount = processedCount;
    }

    public int getProcessedCount() {
        return processedCount;
    }
}
