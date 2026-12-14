public class MyResource implements AutoCloseable {
    private final String name;
    private final boolean failOnClose;

    public MyResource(String name, boolean failOnClose) {
        this.name = name;
        this.failOnClose = failOnClose;
        System.out.println("Ресурс [" + name + "]: open");
    }

    public void use(boolean failDuringUse) {
        System.out.println("Ресурс [" + name + "]: use");
        if (failDuringUse) {
            throw new RuntimeException("Критическая ошибка логики в " + name);
        }
    }

    @Override
    public void close() {
        System.out.println("Ресурс [" + name + "]: close");
        if (failOnClose) {
            throw new IllegalStateException("Сбой при освобождении ресурсов в " + name);
        }
    }
}
