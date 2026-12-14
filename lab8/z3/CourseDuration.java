import java.util.Objects;

public class CourseDuration {
    private final int hours;

    public CourseDuration(int hours) {
        this.hours = hours;
    }

    public CourseDuration add(CourseDuration other) {
        return new CourseDuration(this.hours + other.hours);
    }

    public int getHours() {
        return hours;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CourseDuration that = (CourseDuration) o;
        return hours == that.hours;
    }

    @Override
    public int hashCode() {
        return Objects.hash(hours);
    }

    @Override
    public String toString() {
        return hours + "ч";
    }
}
