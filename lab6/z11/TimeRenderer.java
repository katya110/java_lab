import java.time.ZoneId;
import java.time.ZonedDateTime;

public class TimeRenderer {
    
    public ZonedDateTime renderForUser(Webinar webinar, ZoneId userZone) {
        return webinar.getStartTime().atZone(userZone);
    }

    public ZonedDateTime renderOnServerUnsafe(Webinar webinar) {
        return webinar.getStartTime().atZone(ZoneId.systemDefault());
    }
}
