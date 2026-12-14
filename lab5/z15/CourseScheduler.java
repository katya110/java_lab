import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CourseScheduler<T> {
    private final Map<T, Set<T>> graph = new LinkedHashMap<>();

    public void addVertex(T course) {
        graph.putIfAbsent(course, new LinkedHashSet<>());
    }

    public void addDependency(T course, T prerequisite) {
        addVertex(course);
        addVertex(prerequisite);
        graph.get(prerequisite).add(course);
    }

    public List<T> findSchedule() {
        Map<T, Integer> state = new LinkedHashMap<>();
        for (T node : graph.keySet()) {
            state.put(node, 0);
        }

        List<T> schedule = new ArrayList<>();
        List<T> currentPath = new ArrayList<>();

        for (T node : graph.keySet()) {
            if (state.get(node) == 0) {
                if (dfs(node, state, schedule, currentPath)) {
                    throw new IllegalStateException("Обнаружен цикл зависимостей: " + currentPath);
                }
            }
        }

        Collections.reverse(schedule);
        return schedule;
    }

    private boolean dfs(T node, Map<T, Integer> state, List<T> schedule, List<T> currentPath) {
        state.put(node, 1);
        currentPath.add(node);

        for (T neighbor : graph.getOrDefault(node, Collections.emptySet())) {
            if (state.get(neighbor) == 1) {
                currentPath.add(neighbor);
                return true;
            }
            if (state.get(neighbor) == 0) {
                if (dfs(neighbor, state, schedule, currentPath)) {
                    return true;
                }
            }
        }

        state.put(node, 2);
        currentPath.remove(currentPath.size() - 1);
        schedule.add(node);
        return false;
    }
}
