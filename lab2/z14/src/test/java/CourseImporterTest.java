import org.junit.jupiter.api.Test;
import java.io.IOException;
import static org.junit.jupiter.api.Assertions.*;

public class CourseImporterTest {

    @Test
    void successfulImport() throws Exception {
        CourseImporter importer = new CourseImporter();
        RecordReader reader = new FailingReader(false, false);
        
        importer.importData(reader);
        
        assertEquals(3, importer.getPublishedCourses().size());
        assertTrue(importer.getPublishedCourses().contains("Record 1"));
    }

    @Test
    void importFailsWithMalformedRecordAndCloseError() {
        CourseImporter importer = new CourseImporter();
        RecordReader reader = new FailingReader(true, true);
        
        ImportException ex = assertThrows(ImportException.class, () -> {
            importer.importData(reader);
        });
        
        assertTrue(ex.getCause() instanceof IllegalStateException);
        assertEquals("Malformed record", ex.getCause().getMessage());
        
        assertEquals(1, ex.getCause().getSuppressed().length);
        assertTrue(ex.getCause().getSuppressed()[0] instanceof IOException);
        assertEquals("Close failed", ex.getCause().getSuppressed()[0].getMessage());
        
        assertEquals(1, ex.getProcessedCount());
        
        assertTrue(importer.getPublishedCourses().isEmpty());
    }
}
