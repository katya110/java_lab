public class Course {
    String id;
    String title;

    public Course(String id, String title) {
        this.id = id;
        this.title = title;
    }

    @Override
    public String toString() {
        return id + ":" + title;
    }
}
