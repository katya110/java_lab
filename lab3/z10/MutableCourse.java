public class MutableCourse {
    String id;
    String title;

    public MutableCourse(String id, String title) {
        this.id = id;
        this.title = title;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MutableCourse that = (MutableCourse) o;
        return id.equals(that.id) && title.equals(that.title);
    }

    @Override
    public int hashCode() {
        return 31 * id.hashCode() + title.hashCode();
    }

    @Override
    public String toString() {
        return id + ":" + title;
    }
}
