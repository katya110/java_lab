public class Course implements Comparable<Course> {
    String id;
    String title;
    int score;

    public Course(String id, String title, int score) {
        this.id = id;
        this.title = title;
        this.score = score;
    }

    @Override
    public int compareTo(Course other) {
        return Integer.compare(other.score, this.score);
    }

    @Override
    public String toString() {
        return id + ":" + title + "(" + score + ")";
    }
}
