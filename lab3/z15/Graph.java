import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.Set;

public class Graph<T extends Comparable<? super T>> {
    private final Map<T, Set<T>> adj = new TreeMap<>();

    public void addEdge(T from, T to) {
        if (from == null || to == null) {
            throw new IllegalArgumentException("Вершины не могут быть null");
        }
        if (from.equals(to)) {
            throw new IllegalArgumentException("Петля запрещена: " + from);
        }
        adj.computeIfAbsent(from, k -> new TreeSet<>()).add(to);
        adj.putIfAbsent(to, new TreeSet<>());
    }

    public List<T> topologicalOrder() {
        Map<T, Integer> color = new HashMap<>();
        for (T v : adj.keySet()) {
            color.put(v, 0);
        }
        Deque<T> stack = new ArrayDeque<>();
        List<T> order = new ArrayList<>();

        for (T v : adj.keySet()) {
            if (color.get(v) == 0) {
                dfs(v, color, stack, order);
            }
        }
        Collections.reverse(order);
        return order;
    }

    private void dfs(T v, Map<T, Integer> color, Deque<T> stack, List<T> order) {
        color.put(v, 1);
        stack.push(v);
        for (T to : adj.get(v)) {
            int c = color.get(to);
            if (c == 1) {
                List<T> cycle = new ArrayList<>();
                for (T x : stack) {
                    cycle.add(x);
                    if (x.equals(to)) break;
                }
                Collections.reverse(cycle);
                cycle.add(to);
                throw new IllegalStateException("Найден цикл: " + cycle);
            }
            if (c == 0) {
                dfs(to, color, stack, order);
            }
        }
        stack.pop();
        color.put(v, 2);
        order.add(v);
    }
}
