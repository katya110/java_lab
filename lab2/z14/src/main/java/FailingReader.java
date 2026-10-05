import java.io.IOException;

public class FailingReader implements RecordReader {
    private int callCount = 0;
    private final boolean failOnRead;
    private final boolean failOnClose;

    public FailingReader(boolean failOnRead, boolean failOnClose) {
        this.failOnRead = failOnRead;
        this.failOnClose = failOnClose;
    }

    @Override
    public String readNext() throws Exception {
        callCount++;
        if (callCount == 2 && failOnRead) {
            throw new IllegalStateException("Malformed record");
        }
        if (callCount > 3) {
            return null;
        }
        return "Record " + callCount;
    }

    @Override
    public void close() throws Exception {
        if (failOnClose) {
            throw new IOException("Close failed");
        }
    }

    public int getCallCount() {
        return callCount;
    }
}
