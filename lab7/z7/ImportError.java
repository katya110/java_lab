public class ImportError {
    private final int line;
    private final String message;

    public ImportError(int line, String message) {
        this.line = line;
        this.message = message;
    }

    @Override
    public String toString() {
        return "строка " + line + ": " + message;
    }
}
