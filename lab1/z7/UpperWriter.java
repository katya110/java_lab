public class UpperWriter implements TextWriter {
    private final TextWriter next;

    public UpperWriter(TextWriter next) {
        this.next = next;
    }

    @Override
    public String write(String text) {
        return next.write(text).toUpperCase();
    }
}