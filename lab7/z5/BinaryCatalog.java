import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class BinaryCatalog {
    private static final int MAGIC_HEADER = 0x434F5552;
    private static final int SUPPORTED_VERSION = 1;

    public void writeData(Path path, List<String> courses) {
        try (DataOutputStream out = new DataOutputStream(new BufferedOutputStream(Files.newOutputStream(path)))) {
            out.writeInt(MAGIC_HEADER);
            out.writeInt(SUPPORTED_VERSION);
            out.writeInt(courses.size());
            for (String course : courses) {
                out.writeUTF(course);
            }
        } catch (IOException e) {
            throw new UncheckedIOException("ошибка записи бинарного файла", e);
        }
    }

    public List<String> readData(Path path) {
        List<String> result = new ArrayList<>();
        try (DataInputStream in = new DataInputStream(new BufferedInputStream(Files.newInputStream(path)))) {
            int magic = in.readInt();
            if (magic != MAGIC_HEADER) {
                throw new IllegalStateException("неизвестный формат файла");
            }
            
            int version = in.readInt();
            if (version > SUPPORTED_VERSION) {
                throw new IllegalStateException("версия файла " + version + " не поддерживается");
            }
            
            int count = in.readInt();
            for (int i = 0; i < count; i++) {
                result.add(in.readUTF());
            }
        } catch (EOFException e) {
            throw new IllegalStateException("файл обрезан или поврежден", e);
        } catch (IOException e) {
            throw new UncheckedIOException("ошибка чтения", e);
        }
        return result;
    }
}
