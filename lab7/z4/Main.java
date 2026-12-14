import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;
import java.nio.charset.StandardCharsets;

public class Main {
    public static void main(String[] args) throws Exception {
        Path file = Path.of("lazy_data.txt");
        Files.writeString(file, "строка 1\n\nстрока 2\nстрока 3", StandardCharsets.UTF_8);

        StreamProcessor processor = new StreamProcessor();

        System.out.println("небезопасный вызов (ресурс утекает):");
        Stream<String> leakedStream = processor.readUnsafeAndLeak(file);
        long count = leakedStream.count();
        System.out.println("прочитано строк через утекший стрим: " + count);
        
        System.out.println("\nбезопасный вызов (стрим закрывается внутри):");
        List<String> validData = processor.readSafely(file);
        System.out.println("отфильтрованные данные: " + validData);
    }
}
