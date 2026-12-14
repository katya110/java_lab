public interface Printable {
    default void showInfo() {
        System.out.println(" > Printable: печать документа в консоль");
    }
}
