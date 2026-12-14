import java.time.Duration;
import java.time.Period;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class TimeConceptComparator {
    
    public void compareDstShift() {
        ZoneId zone = ZoneId.of("Europe/Zurich");
        
        ZonedDateTime beforeDst = ZonedDateTime.of(2024, 3, 30, 12, 0, 0, 0, zone);
        
        Period calendarDay = Period.ofDays(1);
        Duration twentyFourHours = Duration.ofHours(24);
        
        ZonedDateTime afterPeriod = beforeDst.plus(calendarDay);
        ZonedDateTime afterDuration = beforeDst.plus(twentyFourHours);
        
        System.out.println("переход на летнее время (весна 2024, цюрих)");
        System.out.println("исходное время: " + beforeDst);
        System.out.println("плюс 1 календарный день (period): " + afterPeriod);
        System.out.println("плюс 24 физических часа (duration): " + afterDuration);
    }
}
