import java.io.DataOutputStream;
import java.io.FileOutputStream;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) throws Exception {
        BinaryCatalog catalog = new BinaryCatalog();
        Path goodFile = Path.of("courses.bin");
        Path wrongVersionFile = Path.of("future.bin");
        Path truncatedFile = Path.of("broken.bin");

        System.out.println("1. успешный сценарий");
        List<String> data = Arrays.asList("java", "sql", "spring");
        catalog.writeData(goodFile, data);
        System.out.println("прочитано: " + catalog.readData(goodFile));

        System.out.println("\n2. неизвестная версия");
        try (DataOutputStream out = new DataOutputStream(new FileOutputStream(wrongVersionFile.toFile()))) {
            out.writeInt(0x434F5552);
            out.writeInt(2);
            out.writeInt(1);
            out.writeUTF("fake");
        }
        try {
            catalog.readData(wrongVersionFile);
        } catch (IllegalStateException e) {
            System.out.println("ошибка перехвачена: " + e.getMessage());
        }

        System.out.println("\n3. обрезанный файл (eof)");
        try (DataOutputStream out = new DataOutputStream(new FileOutputStream(truncatedFile.toFile()))) {
            out.writeInt(0x434F5552);
            out.writeInt(1);
            out.writeInt(10);
            out.writeUTF("java");
        }
        try {
            catalog.readData(truncatedFile);
        } catch (IllegalStateException e) {
            System.out.println("ошибка перехвачена: " + e.getMessage());
        }
    }
}
