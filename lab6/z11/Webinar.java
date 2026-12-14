import java.time.Instant;

public class Webinar {
    private final String title;
    private final Instant startTime;

    public Webinar(String title, Instant startTime) {
        this.title = title;
        this.startTime = startTime;
    }

    public Instant getStartTime() {
        return startTime;
    }

    public String getTitle() {
        return title;
    }
}
