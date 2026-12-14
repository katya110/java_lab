import java.util.ArrayList;
import java.util.List;

public class Importer {
    private int processedCount = 0;
    private final List<String> publishedRecords = new ArrayList<>();

    public void importData(String[] data, boolean failOnClose) {
        List<String> batch = new ArrayList<>();
        try (FaultyReader reader = new FaultyReader(data, failOnClose)) {
            String line;
            while ((line = reader.readNext()) != null) {
                batch.add(line);
                processedCount++;
            }
            publishedRecords.addAll(batch);
        }
    }

    public int getProcessedCount() {
        return processedCount;
    }

    public List<String> getPublishedRecords() {
        return publishedRecords;
    }
}
