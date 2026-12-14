import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class CatalogFileHandler {
    
    public void saveCatalog(Path path, String content) {
        try {
            Files.writeString(path, content, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new UncheckedIOException("ошибка записи файла", e);
        }
    }

    public String loadCatalog(Path path) {
        if (Files.isDirectory(path)) {
            throw new IllegalArgumentException("ожидался файл, а передана директория: " + path);
        }
        if (Files.notExists(path)) {
            throw new IllegalArgumentException("файл не существует: " + path);
        }
        
        try {
            return Files.readString(path, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new UncheckedIOException("ошибка чтения файла", e);
        }
    }
}
