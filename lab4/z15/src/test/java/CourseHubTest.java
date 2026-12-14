import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.Arguments;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import java.util.stream.Stream;

public class CourseHubTest {

    @ParameterizedTest
    @MethodSource("nullArguments")
    public void shouldThrowIllegalArgumentOnNulls(String studentId, String courseId) {
        CourseHub hub = new CourseHub(new FakeDbProvider(false, false, false, null));
        assertThrows(IllegalArgumentException.class, () -> hub.enroll(studentId, courseId));
    }

    static Stream<Arguments> nullArguments() {
        return Stream.of(
            Arguments.of(null, "CS-101"),
            Arguments.of("ST-01", null),
            Arguments.of(null, null)
        );
    }

    @ParameterizedTest
    @CsvSource({
        "'', 'CS-101'",
        "'  ', 'CS-101'",
        "'ST-01', ''",
        "'ST-01', '   '",
        "'ST-01', 'CS_101'",
        "'ST-01', 'cs-101'",
        "'ST-01', 'C$101'"
    })
    public void shouldReturnInvalidInputOnBadFormat(String studentId, String courseId) {
        CourseHub hub = new CourseHub(new FakeDbProvider(false, false, false, null));
        OperationResult result = hub.enroll(studentId, courseId);
        assertEquals(ErrorCode.INVALID_INPUT, result.code());
    }

    @ParameterizedTest
    @CsvSource({
        "true, 10, SUCCESS",
        "true, 1, SUCCESS",
        "true, 0, COURSE_FULL",
        "true, -1, COURSE_FULL",
        "false, 10, COURSE_CLOSED",
        "false, 0, COURSE_CLOSED"
    })
    public void shouldEnforceBusinessRules(boolean isOpen, int seats, ErrorCode expected) {
        Course course = new Course("CS-101", isOpen, seats);
        CourseHub hub = new CourseHub(new FakeDbProvider(false, false, false, course));
        OperationResult result = hub.enroll("ST-01", "CS-101");
        assertEquals(expected, result.code());
    }

    @ParameterizedTest
    @CsvSource({
        "true, false, false, SYSTEM_ERROR",
        "false, true, false, SYSTEM_ERROR",
        "false, false, true, SYSTEM_ERROR"
    })
    public void shouldHandleInfrastructureFailures(boolean failConnect, boolean failFind, boolean failClose, ErrorCode expected) {
        Course course = new Course("CS-101", true, 10);
        CourseHub hub = new CourseHub(new FakeDbProvider(failConnect, failFind, failClose, course));
        OperationResult result = hub.enroll("ST-01", "CS-101");
        assertEquals(expected, result.code());
    }

    @Test
    public void shouldReturnCourseNotFound() {
        CourseHub hub = new CourseHub(new FakeDbProvider(false, false, false, null));
        OperationResult result = hub.enroll("ST-01", "CS-101");
        assertEquals(ErrorCode.COURSE_NOT_FOUND, result.code());
    }

    @Test
    public void shouldPreserveCauseInExceptions() {
         DataAccessException cause = new DataAccessException("Таймаут подключения");
         DataAccessException wrapped = new DataAccessException("Сбой выборки", cause);
         assertEquals("Таймаут подключения", wrapped.getCause().getMessage());
    }

    static class FakeDbProvider implements DatabaseProvider {
        boolean failConnect, failFind, failClose;
        Course course;
        
        FakeDbProvider(boolean failConnect, boolean failFind, boolean failClose, Course course) {
            this.failConnect = failConnect;
            this.failFind = failFind;
            this.failClose = failClose;
            this.course = course;
        }
        
        public DbConnection getConnection() throws DataAccessException {
            if (failConnect) throw new DataAccessException("Сбой подключения");
            return new FakeDbConnection(failFind, failClose, course);
        }
    }

    static class FakeDbConnection implements DbConnection {
        boolean failFind, failClose;
        Course course;
        
        FakeDbConnection(boolean failFind, boolean failClose, Course course) {
            this.failFind = failFind;
            this.failClose = failClose;
            this.course = course;
        }
        
        public Course findCourse(String id) throws DataAccessException {
            if (failFind) throw new DataAccessException("Сбой поиска");
            return course;
        }
        
        public void saveCourse(Course c) throws DataAccessException { }
        
        public void close() throws DataAccessException {
            if (failClose) throw new DataAccessException("Сбой закрытия");
        }
    }
}
