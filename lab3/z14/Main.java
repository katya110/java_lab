public class Main {
    public static void main(String[] args) {
        LruCache<String, Integer> cache = new LruCache<>(3);

        cache.put("A", 1);
        cache.put("B", 2);
        cache.put("C", 3);
        cache.print();

        cache.get("A");
        cache.print();

        cache.put("D", 4);
        cache.print();

        cache.get("B");
        cache.put("E", 5);
        cache.print();

        try {
            cache.put(null, 99);
        } catch (IllegalArgumentException e) {
            System.out.println("Null-политика: " + e.getMessage());
        }

        try {
            cache.get(null);
        } catch (IllegalArgumentException e) {
            System.out.println("Null-политика: " + e.getMessage());
        }
    }
}
