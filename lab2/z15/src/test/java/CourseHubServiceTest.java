import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;

public class CourseHubServiceTest {

    private EnrollmentValidator validator;
    private EnrollmentRepository repository;
    private CourseHubService service;

    @BeforeEach
    void setUp() {
        validator = new EnrollmentValidator();
        repository = new EnrollmentRepository();
        service = new CourseHubService(validator, repository);
    }

    @Test
    void validateAcceptsAge16() {
        validator.validate("s1", "c1", 16);
    }

    @Test
    void validateAcceptsAge99() {
        validator.validate("s1", "c1", 99);
    }

    @Test
    void validateRejectsAge15() {
        assertThrows(IllegalArgumentException.class, () -> validator.validate("s1", "c1", 15));
    }

    @Test
    void validateRejectsAge100() {
        assertThrows(IllegalArgumentException.class, () -> validator.validate("s1", "c1", 100));
    }

    @Test
    void validateRejectsNullStudentId() {
        assertThrows(IllegalArgumentException.class, () -> validator.validate(null, "c1", 20));
    }

    @Test
    void validateRejectsBlankStudentId() {
        assertThrows(IllegalArgumentException.class, () -> validator.validate(" ", "c1", 20));
    }

    @Test
    void validateRejectsNullCourseId() {
        assertThrows(IllegalArgumentException.class, () -> validator.validate("s1", null, 20));
    }

    @Test
    void validateRejectsBlankCourseId() {
        assertThrows(IllegalArgumentException.class, () -> validator.validate("s1", " ", 20));
    }

    @Test
    void repositorySaveSucceeds() throws Exception {
        repository.save("s1", "c1");
    }

    @Test
    void repositorySaveThrowsInfrastructureException() {
        repository.setFailNext(true);
        assertThrows(InfrastructureException.class, () -> repository.save("s1", "c1"));
    }

    @ParameterizedTest(name = "student={0}, course={1}, age={2} -> {3}")
    @CsvSource(nullValues = "NULL", value = {
        "s1, c1, 20, SUCCESS",
        "NULL, c1, 20, INVALID_INPUT",
        " , c1, 20, INVALID_INPUT",
        "s1, NULL, 20, INVALID_INPUT",
        "s1,  , 20, INVALID_INPUT",
        "s1, c1, 15, INVALID_INPUT",
        "s1, c1, 100, INVALID_INPUT",
        "s1, c1, 20, REJECTED",
        "s1, c1, 20, INFRASTRUCTURE_ERROR",
        "s1, c1, 20, INTERNAL_ERROR"
    })
    void serviceEnrollMapsExceptionsToErrorCodes(String studentId, String courseId, int age, String expectedCode) {
        if ("REJECTED".equals(expectedCode)) {
            repository.setRejectNext(true);
        } else if ("INFRASTRUCTURE_ERROR".equals(expectedCode)) {
            repository.setFailNext(true);
        } else if ("INTERNAL_ERROR".equals(expectedCode)) {
            repository = new EnrollmentRepository() {
                @Override
                public void save(String s, String c) {
                    throw new NullPointerException("Unexpected NPE");
                }
            };
            service = new CourseHubService(validator, repository);
        }

        CourseHubResult result = service.enroll(studentId, courseId, age);

        if ("SUCCESS".equals(expectedCode)) {
            assertTrue(result.isSuccess());
            assertNull(result.code());
        } else {
            assertFalse(result.isSuccess());
            assertEquals(ErrorCode.valueOf(expectedCode), result.code());
            assertNotNull(result.cause());
        }
    }
}
