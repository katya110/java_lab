public class TagWriter implements TextWriter {
    private final TextWriter next;

    public TagWriter(TextWriter next) {
        this.next = next;
    }

    @Override
    public String write(String text) {
        return "<b>" + next.write(text) + "</b>";
    }
}