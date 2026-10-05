import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;

public class EnrollmentServiceTest {

    private final EnrollmentService service = new EnrollmentService();

    @ParameterizedTest(name = "status={0}, enrolled={1}/{2}, completed={3}, prereq={4}, attempts={5} -> {6}")
    @CsvSource({
        "OPEN, 10, 30, 2, 2, 0, ACCEPTED",
        "CLOSED, 10, 30, 2, 2, 0, REJECTED_STATUS",
        "OPEN, 30, 30, 2, 2, 0, REJECTED_CAPACITY",
        "OPEN, 10, 30, 1, 2, 0, REJECTED_PREREQ",
        "OPEN, 10, 30, 2, 2, 1, REJECTED_REPEAT"
    })
    void decisionTableCoverage(
            String status, int enrolled, int capacity, int completedCourses, int requiredPrereq,
            int attempts, String expected) {
        Student s = new Student("s1", completedCourses, attempts);
        Course c = new Course("c1", Course.Status.valueOf(status), capacity, enrolled, requiredPrereq);
        assertEquals(EnrollmentResult.valueOf(expected), service.enroll(s, c));
    }
}
