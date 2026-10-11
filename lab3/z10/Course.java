public class Course {
    String id;
    String title;
    int hours;

    public Course(String id, String title, int hours) {
        this.id = id;
        this.title = title;
        this.hours = hours;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Course that = (Course) o;
        return id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

    @Override
    public String toString() {
        return id + ":" + title + "(" + hours + "ч)";
    }
}
