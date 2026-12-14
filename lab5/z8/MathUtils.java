import java.util.List;

public class MathUtils {

    public static <T extends Comparable<? super T>> T max(List<T> list) {
        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException("Список не должен быть пустым");
        }
        
        T maxItem = list.get(0);
        for (int i = 1; i < list.size(); i++) {
            if (list.get(i).compareTo(maxItem) > 0) {
                maxItem = list.get(i);
            }
        }
        return maxItem;
    }
}
