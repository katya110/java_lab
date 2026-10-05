import java.util.ArrayList;
import java.util.List;

public class CourseImporter {
    private final List<String> publishedCourses = new ArrayList<>();

    public void importData(RecordReader reader) throws ImportException {
        List<String> batch = new ArrayList<>();
        int count = 0;
        
        try (reader) {
            String record;
            while ((record = reader.readNext()) != null) {
                count++;
                if (record.contains("BAD")) {
                    throw new IllegalStateException("Malformed record");
                }
                batch.add(record);
            }
            publishedCourses.addAll(batch);
        } catch (IllegalStateException e) {
            throw new ImportException("Import failed at record " + count, count, e);
        } catch (Exception e) {
            throw new ImportException("Import failed at record " + count, count, e);
        }
    }

    public List<String> getPublishedCourses() {
        return publishedCourses;
    }
}
