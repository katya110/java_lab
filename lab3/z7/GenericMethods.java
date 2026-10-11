import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

public class GenericMethods {
    public static <T> T firstOrThrow(List<T> list) {
        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException("Список пуст или null");
        }
        return list.get(0);
    }

    public static <T> void swap(List<T> list, int i, int j) {
        if (list == null) {
            throw new IllegalArgumentException("Список не может быть null");
        }
        if (i < 0 || i >= list.size() || j < 0 || j >= list.size()) {
            throw new IndexOutOfBoundsException("Индексы вне диапазона");
        }
        T temp = list.get(i);
        list.set(i, list.get(j));
        list.set(j, temp);
    }

    public static <T, K> Map<K, T> indexBy(List<T> list, Function<T, K> keyMapper) {
        if (list == null || keyMapper == null) {
            throw new IllegalArgumentException("Список и функция не могут быть null");
        }
        Map<K, T> map = new HashMap<>();
        for (T item : list) {
            K key = keyMapper.apply(item);
            if (map.containsKey(key)) {
                throw new IllegalStateException("Конфликт ключей: ключ " + key + " уже существует");
            }
            map.put(key, item);
        }
        return map;
    }
}
