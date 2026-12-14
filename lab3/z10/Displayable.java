public interface Displayable {
    default void showInfo() {
        System.out.println(" > Displayable: отображение документа на экране");
    }
}
