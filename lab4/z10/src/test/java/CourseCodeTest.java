import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import java.util.stream.Stream;

public class CourseCodeTest {

    @ParameterizedTest(name = "Вход: ''{0}'' -> Ожидаемый результат: ''{1}''")
    @CsvSource({
        "cs-101, CS-101",
        "  Math-202  , MATH-202",
        "Phy-10, PHY-10"
    })
    public void shouldNormalizeValidCodes(String input, String expected) {
        assertEquals(expected, CourseCode.normalize(input));
    }

    @ParameterizedTest(name = "Недопустимый вход: ''{0}''")
    @MethodSource("invalidCodesProvider")
    public void shouldRejectInvalidCodes(String input) {
        assertThrows(IllegalArgumentException.class, () -> CourseCode.normalize(input));
    }

    static Stream<String> invalidCodesProvider() {
        return Stream.of(null, "", "   ", "CS", "101", "CS101", "CS_101");
    }
}
