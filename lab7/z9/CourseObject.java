public class CourseObject {
    private final String name;
    private final int price;

    public CourseObject(String name, int price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public String toString() {
        return "курс: " + name + ", цена: " + price;
    }
}
