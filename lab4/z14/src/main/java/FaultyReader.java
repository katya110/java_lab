public class FaultyReader implements AutoCloseable {
    private final String[] records;
    private final boolean failOnClose;
    private int currentIndex = 0;

    public FaultyReader(String[] records, boolean failOnClose) {
        this.records = records;
        this.failOnClose = failOnClose;
    }

    public String readNext() {
        if (currentIndex >= records.length) {
            return null;
        }
        String record = records[currentIndex++];
        if ("ERROR".equals(record)) {
            throw new MalformedRecordException("Некорректная запись на индексе " + (currentIndex - 1));
        }
        return record;
    }

    @Override
    public void close() {
        if (failOnClose) {
            throw new CloseException("Сбой при закрытии ресурса");
        }
    }
}
