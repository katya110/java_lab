import java.io.BufferedReader;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class LargeFileProcessor {
    private final int errorAbortThreshold;
    private final int maxErrorDisplay;

    public LargeFileProcessor(int errorAbortThreshold, int maxErrorDisplay) {
        this.errorAbortThreshold = errorAbortThreshold;
        this.maxErrorDisplay = maxErrorDisplay;
    }

    public ImportMetrics processFile(Path path) {
        int processed = 0;
        int errorsCount = 0;
        List<String> topErrors = new ArrayList<>();
        boolean aborted = false;

        try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                processed++;
                
                if (line.contains("error")) {
                    errorsCount++;
                    if (topErrors.size() < maxErrorDisplay) {
                        topErrors.add("ошибка в строке " + processed + ": " + line);
                    }
                }
                
                if (errorsCount >= errorAbortThreshold) {
                    aborted = true;
                    break;
                }
            }
        } catch (IOException e) {
            throw new UncheckedIOException("ошибка чтения потока", e);
        }

        return new ImportMetrics(processed, errorsCount, topErrors, aborted);
    }
}
