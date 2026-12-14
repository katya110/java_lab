public class Course extends BaseEntity {
    private String title = "Без названия";
    private int hours = 0;

    public Course(String id) {
        super(id);
    }
    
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
