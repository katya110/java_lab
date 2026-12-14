import java.util.LinkedHashMap;
import java.util.Map;

public class LruCache<K, V> {
    private final int capacity;
    private final Map<K, V> cache;

    public LruCache(int capacity) {
        this.capacity = capacity;
        this.cache = new LinkedHashMap<>(capacity, 0.75f, true) {
            @Override
            protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
                return size() > LruCache.this.capacity;
            }
        };
    }

    public void put(K key, V value) {
        if (key == null || value == null) {
            throw new IllegalArgumentException("Null keys or values are not supported");
        }
        cache.put(key, value);
    }

    public V get(K key) {
        if (key == null) {
            throw new IllegalArgumentException("Null keys are not supported");
        }
        return cache.get(key);
    }
    
    public void printState() {
        System.out.println(cache);
    }
}
