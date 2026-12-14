import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class EnrollmentServiceTest {

    @ParameterizedTest(name = "Статус: {0}, Места: {1}, Пререквизит: {2}, Повторно: {3} -> {4}")
    @CsvSource({
        "CLOSED, true,  true,  false, REJECTED",
        "OPEN,   false, true,  false, REJECTED",
        "OPEN,   true,  false, false, REJECTED",
        "OPEN,   true,  true,  true,  REJECTED",
        "OPEN,   true,  true,  false, APPROVED"
    })
    public void shouldEvaluateDecisionTable(
            EnrollmentService.Status status,
            boolean hasSeats,
            boolean hasPrerequisite,
            boolean alreadyEnrolled,
            EnrollmentService.Result expected) {

        EnrollmentService service = new EnrollmentService();
        EnrollmentService.Result actual = service.enroll(status, hasSeats, hasPrerequisite, alreadyEnrolled);
        
        assertEquals(expected, actual);
    }
}
