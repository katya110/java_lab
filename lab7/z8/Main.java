import java.io.BufferedWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) throws Exception {
        Path largeFile = Path.of("large_data.txt");
        
        try (BufferedWriter writer = Files.newBufferedWriter(largeFile, StandardCharsets.UTF_8)) {
            for (int i = 1; i <= 100_000; i++) {
                if (i % 1000 == 0) {
                    writer.write("bad_error_data_" + i + "\n");
                } else {
                    writer.write("valid_data_" + i + "\n");
                }
            }
        }

        LargeFileProcessor processor = new LargeFileProcessor(3, 2);
        
        System.out.println("запуск потоковой обработки (лимит ошибок: 3, вывод: 2)");
        ImportMetrics metrics = processor.processFile(largeFile);
        metrics.print();
    }
}
