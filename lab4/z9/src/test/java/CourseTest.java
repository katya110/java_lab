import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CourseTest {

    @Test
    public void shouldThrowExceptionWhenBelowMinimum() {
        Course course = new Course();
        assertThrows(IllegalArgumentException.class, () -> course.setDuration(0));
    }

    @Test
    public void shouldAcceptMinimumDuration() {
        Course course = new Course();
        course.setDuration(1);
        assertEquals(1, course.getDurationHours());
    }

    @Test
    public void shouldAcceptMaximumDuration() {
        Course course = new Course();
        course.setDuration(100);
        assertEquals(100, course.getDurationHours());
    }

    @Test
    public void shouldThrowExceptionWhenAboveMaximum() {
        Course course = new Course();
        assertThrows(IllegalArgumentException.class, () -> course.setDuration(101));
    }
}
