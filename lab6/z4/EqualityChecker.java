public class EqualityChecker {
    
    public boolean isSameReference(Integer first, Integer second) {
        return first == second;
    }

    public boolean isSameValue(Integer first, Integer second) {
        if (first == null || second == null) {
            return first == second;
        }
        return first.equals(second);
    }
}
