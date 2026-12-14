import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class BufferedTextProcessor {
    
    public FileStatistics process(Path source, Path destination) {
        int linesCount = 0;
        int charsCount = 0;

        try (BufferedReader reader = Files.newBufferedReader(source, StandardCharsets.UTF_8);
             BufferedWriter writer = Files.newBufferedWriter(destination, StandardCharsets.UTF_8)) {

            String line;
            while ((line = reader.readLine()) != null) {
                linesCount++;
                charsCount += line.length();
                
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            throw new UncheckedIOException("ошибка потоковой обработки", e);
        }

        return new FileStatistics(linesCount, charsCount);
    }
}
