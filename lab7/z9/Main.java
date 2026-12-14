import java.io.*;
import java.nio.file.Path;
import java.util.zip.CRC32;

public class Main {
    public static void main(String[] args) throws Exception {
        VersionedRepository repo = new VersionedRepository();
        Path v1File = Path.of("data_v1.bin");
        Path v2File = Path.of("data_v2.bin");
        Path corruptedFile = Path.of("corrupt.bin");

        System.out.println("создание легаси файла версии 1 (только имя)...");
        try (ByteArrayOutputStream b = new ByteArrayOutputStream(); DataOutputStream d = new DataOutputStream(b)) {
            d.writeUTF("java legacy");
            byte[] p = b.toByteArray();
            CRC32 c = new CRC32(); c.update(p);
            try (DataOutputStream f = new DataOutputStream(new FileOutputStream(v1File.toFile()))) {
                f.writeInt(0x56455253); f.writeInt(1); f.writeLong(c.getValue()); f.writeInt(p.length); f.write(p);
            }
        }
        System.out.println("чтение v1: " + repo.read(v1File));

        System.out.println("\nзапись файла версии 2 (имя + цена)...");
        CourseObject courseV2 = new CourseObject("spring advanced", 500);
        repo.writeV2(v2File, courseV2);
        System.out.println("чтение v2: " + repo.read(v2File));

        System.out.println("\nсимуляция повреждения битов на жестком диске...");
        byte[] bytes = java.nio.file.Files.readAllBytes(v2File);
        bytes[bytes.length - 1] = (byte) (bytes[bytes.length - 1] + 1); // ломаем последний байт пейлоада
        java.nio.file.Files.write(corruptedFile, bytes);
        
        try {
            repo.read(corruptedFile);
        } catch (IllegalStateException e) {
            System.out.println("перехват повреждения: " + e.getMessage());
        }
    }
}
