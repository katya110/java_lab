public class BaseProcessor {
    public String process(String data) {
        return "base: " + data;
    }

    public BaseProcessor create() {
        return new BaseProcessor();
    }

    void reset() {
        System.out.println("base reset");
    }

    public void transform(String input) {
        System.out.println("base transform: " + input);
    }
}