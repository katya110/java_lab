import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class CourseScheduler {
    
    public ZonedDateTime createDefault(LocalDateTime localTime, ZoneId zone) {
        return ZonedDateTime.of(localTime, zone);
    }

    public ZonedDateTime scheduleClassStrict(LocalDateTime localTime, ZoneId zone) {
        if (zone.getRules().getValidOffsets(localTime).isEmpty()) {
            throw new IllegalArgumentException("занятие попало на несуществующее время из-за перевода часов");
        }
        return ZonedDateTime.of(localTime, zone);
    }

    public ZonedDateTime addLogicalDay(ZonedDateTime time) {
        return time.plusDays(1);
    }

    public ZonedDateTime addPhysicalHours(ZonedDateTime time, long hours) {
        return time.plusHours(hours);
    }
}
