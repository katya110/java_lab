import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CourseTest {

    @Test
    void completeHoursAddsToTotalAndDoesNotFinishUntilRequired() {
        // Arrange
        Course course = new Course("Java", 40);

        // Act
        course.completeHours(10);

        // Assert
        assertEquals(10, course.getCompletedHours(), "должно быть 10 часов");
        assertFalse(course.isFinished(), "курс не должен быть завершён");
    }
}
