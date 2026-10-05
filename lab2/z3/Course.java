public class Course {
    private final String id;
    private final String title;
    private final int capacity;

    public Course(String id, String title, int capacity) {
        this.id = id;
        this.title = title;
        this.capacity = capacity;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public int getCapacity() { return capacity; }
}
