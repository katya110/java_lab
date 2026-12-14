import java.util.List;

public class ImportResult {
    private final List<String> data;
    private final List<ImportError> errors;
    private final boolean success;

    private ImportResult(List<String> data, List<ImportError> errors, boolean success) {
        this.data = data;
        this.errors = errors;
        this.success = success;
    }

    public static ImportResult success(List<String> data) {
        return new ImportResult(data, List.of(), true);
    }

    public static ImportResult failure(List<ImportError> errors) {
        return new ImportResult(List.of(), errors, false);
    }

    public boolean isSuccess() {
        return success;
    }

    public List<String> getData() {
        if (!success) {
            throw new IllegalStateException("попытка получить данные из проваленного импорта");
        }
        return data;
    }

    public List<ImportError> getErrors() {
        return errors;
    }
}
