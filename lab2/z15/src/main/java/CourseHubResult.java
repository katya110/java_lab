public record CourseHubResult(ErrorCode code, String message, Throwable cause) {
    public boolean isSuccess() {
        return code == null;
    }
    public static CourseHubResult success() {
        return new CourseHubResult(null, "OK", null);
    }
    public static CourseHubResult failure(ErrorCode code, String message, Throwable cause) {
        return new CourseHubResult(code, message, cause);
    }
}
