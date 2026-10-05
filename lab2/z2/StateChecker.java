public class StateChecker {
    public static void invalidState() {
        throw new IllegalStateException("объект не инициализирован");
    }
}
