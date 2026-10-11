public class Result<T> {
    private final T value;
    private final String error;
    private final boolean isSuccess;

    private Result(T value, String error, boolean isSuccess) {
        this.value = value;
        this.error = error;
        this.isSuccess = isSuccess;
    }

    public static <T> Result<T> success(T value) {
        if (value == null) {
            throw new IllegalArgumentException("Значение не может быть null");
        }
        return new Result<>(value, null, true);
    }

    public static <T> Result<T> failure(String error) {
        if (error == null || error.isEmpty()) {
            throw new IllegalArgumentException("Текст ошибки не может быть пустым");
        }
        return new Result<>(null, error, false);
    }

    public T getValue() {
        if (!isSuccess) {
            throw new IllegalStateException("Нельзя получить значение из ошибки");
        }
        return value;
    }

    public String getError() {
        if (isSuccess) {
            throw new IllegalStateException("Нельзя получить ошибку из успеха");
        }
        return error;
    }

    @Override
    public String toString() {
        return isSuccess ? "Успех: " + value : "Ошибка: " + error;
    }
}
