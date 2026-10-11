public class Main {
    public static void main(String[] args) {
        UnsafeRemove.demo();
        System.out.println();
        SafeRemove.viaIterator();
        System.out.println();
        SafeRemove.viaRemoveIf();
    }
}
