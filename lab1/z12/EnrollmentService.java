public class EnrollmentService {
    public static String handleResult(EnrollmentResult result) {
        return switch (result) {
            case Accepted a -> "зачислен: " + a.message();
            case Rejected r -> "отказано: " + r.reason();
            case WaitListed w -> "в очереди на позиции: " + w.position();
            case Pending p -> "ожидает: " + p.note();
        };
    }
}