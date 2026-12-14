import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.function.Function;

public class ListUtils {

    public static <T> T firstOrThrow(List<T> list) {
        if (list == null || list.isEmpty()) {
            throw new NoSuchElementException("Список пуст или равен null");
        }
        return list.get(0);
    }

    public static <T> void swap(List<T> list, int i, int j) {
        T temp = list.get(i);
        list.set(i, list.get(j));
        list.set(j, temp);
    }

    public static <T, K> Map<K, T> indexBy(List<T> list, Function<T, K> keyExtractor) {
        Map<K, T> index = new HashMap<>();
        for (T item : list) {
            K key = keyExtractor.apply(item);
            if (index.containsKey(key)) {
                throw new IllegalStateException("Конфликт ключей: дублирующийся ключ '" + key + "'");
            }
            index.put(key, item);
        }
        return index;
    }
}
