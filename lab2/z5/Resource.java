public class Resource implements AutoCloseable {
    private final String name;
    private boolean failOnUse;
    private boolean failOnClose;

    public Resource(String name) {
        this.name = name;
        System.out.println("  [open] " + name);
    }

    public void setFailOnUse(boolean fail) { this.failOnUse = fail; }
    public void setFailOnClose(boolean fail) { this.failOnClose = fail; }

    public void use() throws Exception {
        System.out.println("  [use] " + name);
        if (failOnUse) throw new RuntimeException("ошибка в работе: " + name);
    }

    @Override
    public void close() throws Exception {
        System.out.println("  [close] " + name);
        if (failOnClose) throw new Exception("ошибка при закрытии: " + name);
    }
}
