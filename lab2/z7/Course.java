public class Course {
    private final String id;
    private final String title;
    private final int price;

    public Course(String id, String title, int price) {
        this.id = id;
        this.title = title;
        this.price = price;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public int getPrice() { return price; }
}
