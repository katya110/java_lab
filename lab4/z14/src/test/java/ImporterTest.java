import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ImporterTest {

    @Test
    public void shouldCaptureMainAndSuppressedExceptionsAndPreventPartialPublish() {
        Importer importer = new Importer();
        String[] data = {"Row1", "Row2", "ERROR", "Row4"};

        MalformedRecordException mainException = assertThrows(
            MalformedRecordException.class,
            () -> importer.importData(data, true)
        );

        assertEquals("Некорректная запись на индексе 2", mainException.getMessage());

        Throwable[] suppressed = mainException.getSuppressed();
        assertEquals(1, suppressed.length);
        assertTrue(suppressed[0] instanceof CloseException);
        assertEquals("Сбой при закрытии ресурса", suppressed[0].getMessage());

        assertEquals(2, importer.getProcessedCount());
        assertTrue(importer.getPublishedRecords().isEmpty());
    }
}
