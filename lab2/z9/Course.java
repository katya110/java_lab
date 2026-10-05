public class Course {
    private final String title;
    private int duration;

    private static final int MIN_DURATION = 10;
    private static final int MAX_DURATION = 100;

    public Course(String title, int duration) {
        this.title = title;
        setDuration(duration);
    }

    public void setDuration(int duration) {
        if (duration < MIN_DURATION) {
            throw new IllegalArgumentException("продолжительность не может быть меньше " + MIN_DURATION);
        }
        if (duration > MAX_DURATION) {
            throw new IllegalArgumentException("продолжительность не может быть больше " + MAX_DURATION);
        }
        this.duration = duration;
    }

    public String getTitle() { return title; }
    public int getDuration() { return duration; }
}
