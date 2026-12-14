import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CourseTest {

    @Test
    public void shouldIncreaseCompletedHoursWhenPositiveHoursAdded() {
        Course course = new Course();
        int initialHours = course.getCompletedHours();
        int hoursToAdd = 15;

        course.completeHours(hoursToAdd);

        assertEquals(initialHours + hoursToAdd, course.getCompletedHours());
    }
}
