import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.MethodOrderer.Random;
import org.junit.jupiter.api.io.TempDir;
import java.nio.file.Files;
import java.nio.file.Path;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@TestMethodOrder(Random.class)
public class RobustTest {

    @BeforeEach
    public void setUp() {
        GlobalCounter.reset();
    }

    @Test
    public void shouldWorkIndependentlyFirst() {
        GlobalCounter.increment();
        assertEquals(1, GlobalCounter.get());
    }

    @Test
    public void shouldWorkIndependentlySecond() {
        GlobalCounter.increment();
        GlobalCounter.increment();
        assertEquals(2, GlobalCounter.get());
    }

    @Test
    public void shouldNotDependOnCurrentDirectory(@TempDir Path tempDir) throws Exception {
        Path testFile = tempDir.resolve("test.txt");
        Files.writeString(testFile, "data");
        assertTrue(Files.exists(testFile));
    }

    @Test
    public void shouldNotDependOnExactToString() {
        DataEntity entity = new DataEntity("Java");
        String result = entity.toString();
        
        assertTrue(result.contains("name='Java'"));
        assertTrue(result.startsWith("DataEntity{"));
    }
}
