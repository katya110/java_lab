import java.io.BufferedWriter;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class SafeFileWriter {

    public void writeSafely(Path targetFile, String content) {
        Path directory = targetFile.getParent();
        if (directory == null) {
            directory = Path.of("");
        }

        Path tempFile = null;
        try {
            tempFile = Files.createTempFile(directory, "catalog_", ".tmp");
            
            try (BufferedWriter writer = Files.newBufferedWriter(tempFile, StandardCharsets.UTF_8)) {
                writer.write(content);
                writer.flush();
            }

            try {
                Files.move(tempFile, targetFile, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
                System.out.println("успешно применено атомарное перемещение");
            } catch (AtomicMoveNotSupportedException e) {
                Files.move(tempFile, targetFile, StandardCopyOption.REPLACE_EXISTING);
                System.out.println("атомарное перемещение не поддерживается, использовано обычное");
            }

        } catch (IOException e) {
            throw new UncheckedIOException("сбой безопасной записи", e);
        } finally {
            if (tempFile != null && Files.exists(tempFile)) {
                try {
                    Files.delete(tempFile);
                } catch (IOException ignored) {
                }
            }
        }
    }
}
