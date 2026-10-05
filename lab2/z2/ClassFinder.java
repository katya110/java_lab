public class ClassFinder {
    public static void loadClass() throws ClassNotFoundException {
        Class.forName("NonExistentClass");
    }
}
