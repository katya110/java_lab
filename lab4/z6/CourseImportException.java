public class CourseImportException extends RuntimeException {
    private final int recordNumber;

    public CourseImportException(int recordNumber, String message, Throwable cause) {
        super(message, cause);
        this.recordNumber = recordNumber;
    }

    public int getRecordNumber() {
        return recordNumber;
    }
}
