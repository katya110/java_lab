import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.zip.CRC32;

public class VersionedRepository {
    private static final int MAGIC = 0x56455253;

    public void writeV2(Path path, CourseObject course) {
        try (ByteArrayOutputStream baos = new ByteArrayOutputStream();
             DataOutputStream payloadOut = new DataOutputStream(baos)) {
             
            payloadOut.writeUTF(course.toString().substring(6, course.toString().indexOf(",")));
            payloadOut.writeInt(Integer.parseInt(course.toString().substring(course.toString().lastIndexOf(" ") + 1)));

            byte[] payload = baos.toByteArray();
            
            CRC32 crc = new CRC32();
            crc.update(payload);
            long checksum = crc.getValue();

            try (DataOutputStream fileOut = new DataOutputStream(new BufferedOutputStream(Files.newOutputStream(path)))) {
                fileOut.writeInt(MAGIC);
                fileOut.writeInt(2);
                fileOut.writeLong(checksum);
                fileOut.writeInt(payload.length);
                fileOut.write(payload);
            }
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    public CourseObject read(Path path) {
        try (DataInputStream in = new DataInputStream(new BufferedInputStream(Files.newInputStream(path)))) {
            int magic = in.readInt();
            if (magic != MAGIC) throw new IllegalStateException("неверный формат файла");
            
            int version = in.readInt();
            if (version > 2) throw new IllegalStateException("неизвестная версия: " + version);
            
            long expectedChecksum = in.readLong();
            int length = in.readInt();
            byte[] payload = in.readNBytes(length);
            
            CRC32 crc = new CRC32();
            crc.update(payload);
            if (crc.getValue() != expectedChecksum) {
                throw new IllegalStateException("контрольная сумма не совпадает, файл поврежден");
            }

            try (DataInputStream payloadIn = new DataInputStream(new ByteArrayInputStream(payload))) {
                if (version == 1) {
                    String name = payloadIn.readUTF();
                    return new CourseObject(name, 0); // миграция старых данных (дефолтная цена 0)
                } else {
                    String name = payloadIn.readUTF();
                    int price = payloadIn.readInt();
                    return new CourseObject(name, price);
                }
            }
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
