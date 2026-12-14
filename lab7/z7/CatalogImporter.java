import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class CatalogImporter {
    
    public ImportResult importData(Path path) {
        List<String> parsedData = new ArrayList<>();
        List<ImportError> errors = new ArrayList<>();

        try (Stream<String> lines = Files.lines(path)) {
            int lineNumber = 1;
            for (String line : (Iterable<String>) lines::iterator) {
                if (line.isBlank()) {
                    errors.add(new ImportError(lineNumber, "пустая строка"));
                } else if (!line.startsWith("курс:")) {
                    errors.add(new ImportError(lineNumber, "отсутствует обязательный префикс 'курс:'"));
                } else {
                    parsedData.add(line.substring(5).strip());
                }
                lineNumber++;
            }
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }

        if (!errors.isEmpty()) {
            return ImportResult.failure(errors);
        }
        
        return ImportResult.success(parsedData);
    }
}
