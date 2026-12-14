import java.util.List;

public class CollectionUtils {

    public static <T> void copy(List<? extends T> producer, List<? super T> consumer) {
        for (T item : producer) {
            consumer.add(item);
        }
    }
}
