import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.charset.StandardCharsets;

public class Main {
    public static void main(String[] args) throws Exception {
        Path target = Path.of("important_catalog.txt");
        
        Files.writeString(target, "старые данные", StandardCharsets.UTF_8);
        System.out.println("до перезаписи: " + Files.readString(target, StandardCharsets.UTF_8));
        
        SafeFileWriter writer = new SafeFileWriter();
        writer.writeSafely(target, "новые сверхважные данные");
        
        System.out.println("после перезаписи: " + Files.readString(target, StandardCharsets.UTF_8));
    }
}
