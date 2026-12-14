public class TrackedResource implements AutoCloseable {
    private final String name;

    public TrackedResource(String name) {
        this.name = name;
        System.out.println("ресурс открыт: " + name);
    }

    public void read() {
        System.out.println("чтение из: " + name);
    }

    public void write() {
        System.out.println("запись в: " + name);
    }

    @Override
    public void close() {
        System.out.println("ресурс закрыт: " + name);
    }
}
