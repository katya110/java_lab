import java.time.Instant;
import java.time.LocalDate;
import java.time.Period;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class Webinar {
    private final ZonedDateTime firstClass;
    private final int totalClasses;
    private final Period interval;
    private final Money basePrice;
    private final Money earlyBirdPrice;
    private final Instant earlyBirdDeadline;

    public Webinar(ZonedDateTime firstClass, int totalClasses, Period interval, 
                   Money basePrice, Money earlyBirdPrice, Instant earlyBirdDeadline) {
        this.firstClass = firstClass;
        this.totalClasses = totalClasses;
        this.interval = interval;
        this.basePrice = basePrice;
        this.earlyBirdPrice = earlyBirdPrice;
        this.earlyBirdDeadline = earlyBirdDeadline;
    }

    public Money determinePrice(Instant purchaseMoment) {
        if (purchaseMoment.isBefore(earlyBirdDeadline) || purchaseMoment.equals(earlyBirdDeadline)) {
            return earlyBirdPrice;
        }
        return basePrice;
    }

    public int getRemainingClasses(LocalDate cancelDate, ZoneId userZone) {
        int remaining = 0;
        ZonedDateTime current = firstClass;
        
        for (int i = 0; i < totalClasses; i++) {
            LocalDate classLocalUserDate = current.withZoneSameInstant(userZone).toLocalDate();
            if (!classLocalUserDate.isBefore(cancelDate)) {
                remaining++;
            }
            current = current.plus(interval);
        }
        
        return remaining;
    }

    public int getTotalClasses() {
        return totalClasses;
    }

    public void printSchedule(ZoneId userZone) {
        ZonedDateTime current = firstClass;
        for (int i = 0; i < totalClasses; i++) {
            ZonedDateTime userTime = current.withZoneSameInstant(userZone);
            System.out.println("занятие " + (i + 1) + ": " + userTime);
            current = current.plus(interval);
        }
    }
}
