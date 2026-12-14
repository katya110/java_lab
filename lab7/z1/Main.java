import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) {
        CatalogFileHandler handler = new CatalogFileHandler();
        Path dirPath = Path.of("test_catalog_dir");
        Path filePath = Path.of("catalog.txt");
        Path missingPath = Path.of("missing.txt");

        try {
            Files.createDirectories(dirPath);
            
            System.out.println("сценарий 1: чтение директории вместо файла");
            handler.loadCatalog(dirPath);
        } catch (Exception e) {
            System.out.println("ошибка перехвачена: " + e.getMessage());
        }

        try {
            System.out.println("\nсценарий 2: чтение несуществующего файла");
            handler.loadCatalog(missingPath);
        } catch (Exception e) {
            System.out.println("ошибка перехвачена: " + e.getMessage());
        }

        try {
            System.out.println("\nсценарий 3: запись и последующее чтение файла");
            handler.saveCatalog(filePath, "java, spring, sql");
            String content = handler.loadCatalog(filePath);
            System.out.println("содержимое файла: " + content);
        } catch (Exception e) {
            System.out.println("ошибка перехвачена: " + e.getMessage());
        }
    }
}
