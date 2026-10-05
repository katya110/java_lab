public class Course extends BaseEntity {
    private final String title;
    private final int hours;

    public Course(String id, String title, int hours) {
        super(id);
        this.title = title;
        this.hours = hours;
    }

    public String getTitle() {
        return title;
    }

    public int getHours() {
        return hours;
    }
}