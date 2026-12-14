public class Processor {
    public static String handle(EnrollmentResult result) {
        return switch (result) {
            case Accepted a -> "Статус: Зачислен";
            case Rejected r -> "Статус: Отказ, причина - " + r.reason();
            case WaitListed w -> "Статус: В ожидании, позиция - " + w.position();
            case ReviewPending rp -> "Статус: На ручном рассмотрении";
        };
    }
}
