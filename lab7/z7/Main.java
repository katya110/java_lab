import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) throws Exception {
        CatalogImporter importer = new CatalogImporter();

        System.out.println("сценарий 1: полностью валидный файл");
        Path validFile = Path.of("valid.txt");
        Files.writeString(validFile, "курс: java\nкурс: spring\nкурс: sql", StandardCharsets.UTF_8);
        
        ImportResult validResult = importer.importData(validFile);
        System.out.println("статус: атомарный импорт успешен");
        System.out.println("опубликованные данные: " + validResult.getData());
        
        System.out.println();

        System.out.println("сценарий 2: файл с ошибками в середине");
        Path invalidFile = Path.of("invalid.txt");
        String badContent = "курс: java\nпросто какой-то текст\nкурс: spring\n\nкурс: sql";
        Files.writeString(invalidFile, badContent, StandardCharsets.UTF_8);
        
        ImportResult invalidResult = importer.importData(invalidFile);
        System.out.println("статус: атомарный импорт отклонен целиком");
        System.out.println("причина (список найденных ошибок):");
        for (ImportError error : invalidResult.getErrors()) {
            System.out.println(" - " + error);
        }
    }
}
