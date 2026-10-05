public interface Second {
    default String greet() {
        return "привет от Second";
    }
}