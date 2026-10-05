public class TextProcessor extends BaseProcessor {
    @Override
    public String process(String data) {
        return "text: " + data.toUpperCase();
    }

    @Override
    public TextProcessor create() {
        return new TextProcessor();
    }

    @Override
    public void reset() {
        System.out.println("text reset");
    }

    public void transform(String input, int limit) {
        System.out.println("text transform: " + input.substring(0, Math.min(limit, input.length())));
    }
}