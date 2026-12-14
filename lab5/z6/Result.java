public class Result<T> {
    private final T data;
    private final String errorMessage;
    private final boolean success;

    private Result(T data, String errorMessage, boolean success) {
        this.data = data;
        this.errorMessage = errorMessage;
        this.success = success;
    }

    public static <T> Result<T> success(T data) {
        if (data == null) {
            throw new IllegalArgumentException("Данные не могут быть null при успехе");
        }
        return new Result<>(data, null, true);
    }

    public static <T> Result<T> error(String message) {
        if (message == null || message.trim().isEmpty()) {
            throw new IllegalArgumentException("Сообщение об ошибке не может быть пустым");
        }
        return new Result<>(null, message, false);
    }

    public boolean isSuccess() {
        return success;
    }

    public T getData() {
        if (!success) {
            throw new IllegalStateException("Нет данных: результат содержит ошибку");
        }
        return data;
    }

    public String getErrorMessage() {
        if (success) {
            throw new IllegalStateException("Нет ошибки: результат успешен");
        }
        return errorMessage;
    }

    @Override
    public String toString() {
        return success ? "Success[" + data + "]" : "Error[" + errorMessage + "]";
    }
}
