public class Main {
    public static void main(String[] args) {
        LruCache<Integer, String> cache = new LruCache<>(3);

        cache.put(1, "A");
        cache.put(2, "B");
        cache.put(3, "C");
        System.out.print("После вставки 1, 2, 3: ");
        cache.printState();

        cache.get(1);
        System.out.print("После доступа к ключу 1: ");
        cache.printState();

        cache.put(4, "D");
        System.out.print("После вставки 4 (вытеснение): ");
        cache.printState();

        cache.put(3, "C_UPDATED");
        System.out.print("После обновления ключа 3: ");
        cache.printState();
    }
}
