import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.charset.StandardCharsets;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        Path source = Path.of("input.txt");
        Path destination = Path.of("output.txt");
        
        Files.writeString(source, "первая строка текста\nвторая строка\nтретья", StandardCharsets.UTF_8);

        System.out.println("начало потокового копирования...");
        System.out.println("источник: " + source.toAbsolutePath());
        System.out.println("назначение: " + destination.toAbsolutePath());
        
        BufferedTextProcessor processor = new BufferedTextProcessor();
        FileStatistics stats = processor.process(source, destination);

        System.out.println("\nкопирование завершено успешно.");
        System.out.println("прочитано и записано строк: " + stats.getLines());
        System.out.println("символов обработано (без учета переносов): " + stats.getCharacters());
        
        System.out.println("\nсодержимое итогового файла:");
        System.out.println(Files.readString(destination, StandardCharsets.UTF_8));
    }
}
