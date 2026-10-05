public class Parser {
    public static int parseHours(String line) {
        String[] parts = line.split(",");
        return Integer.parseInt(parts[1]);
    }
}
