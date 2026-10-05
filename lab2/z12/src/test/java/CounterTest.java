import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class CounterTest {

    private Counter counter;

    @BeforeEach
    void setUp() {
        counter = new Counter();
    }

    @Test
    void incrementIncreasesValueByOne() {
        counter.increment();
        assertEquals(1, counter.getValue());
    }

    @Test
    void incrementCanBeCalledMultipleTimes() {
        counter.increment();
        counter.increment();
        counter.increment();
        assertEquals(3, counter.getValue());
    }

    @Test
    void toStringContainsValueNotTimestamp() {
        String repr = counter.toString();
        assertTrue(repr.startsWith("Counter[value=0"),
            "toString должен начинаться с 'Counter[value=0', но получен: " + repr);
    }

    @Test
    void eachTestGetsFreshInstance() {
        assertEquals(0, counter.getValue(), "каждый тест должен получать свежий counter");
    }
}
