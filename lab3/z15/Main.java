import java.util.List;

public class Main {
    public static void main(String[] args) {
        Graph<String> ok = new Graph<>();
        ok.addEdge("Math", "Algorithms");
        ok.addEdge("Programming", "Algorithms");
        ok.addEdge("Algorithms", "Databases");
        ok.addEdge("Programming", "Databases");

        List<String> order = ok.topologicalOrder();
        System.out.println("Допустимый порядок: " + order);

        Graph<String> bad = new Graph<>();
        bad.addEdge("A", "B");
        bad.addEdge("B", "C");
        bad.addEdge("C", "A");

        try {
            bad.topologicalOrder();
        } catch (IllegalStateException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
