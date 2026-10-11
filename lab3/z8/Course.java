public class Course implements Comparable<Course> {
    String title;
    int hours;

    public Course(String title, int hours) {
        this.title = title;
        this.hours = hours;
    }

    @Override
    public int compareTo(Course other) {
        return Integer.compare(this.hours, other.hours);
    }

    @Override
    public String toString() {
        return title + " (" + hours + "ч)";
    }
}
