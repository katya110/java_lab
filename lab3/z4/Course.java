public class Course {
    String title;
    int hours;

    public Course(String title, int hours) {
        this.title = title;
        this.hours = hours;
    }

    @Override
    public String toString() {
        return title + " (" + hours + "ч)";
    }
}
