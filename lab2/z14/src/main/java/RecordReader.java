import java.io.IOException;

public interface RecordReader extends AutoCloseable {
    String readNext() throws Exception;
    
    @Override
    void close() throws Exception;
}
