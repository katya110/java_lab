import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CourseTest {

    @Test
    void applyDiscountRejectsNegativePercentAndLeavesStateUnchanged() {
        Course course = new Course("c1", "Java", 1000);

        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> course.applyDiscount(-10)
        );

        assertEquals("Процент скидки должен быть от 0 до 100, получено: -10", exception.getMessage());
        assertEquals(1000, course.getPrice());
        assertEquals(0, course.getDiscountApplied());
        assertEquals("Java", course.getTitle());
    }
}
