import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class Main {
    public static void main(String[] args) {
        CourseScheduler scheduler = new CourseScheduler();
        ZoneId zone = ZoneId.of("Europe/Zurich");
        
        LocalDateTime missingTime = LocalDateTime.of(2024, 3, 31, 2, 30);
        
        System.out.println("создание по умолчанию для пропущенного времени:");
        ZonedDateTime defaultTime = scheduler.createDefault(missingTime, zone);
        System.out.println("запрошено 02:30, java неявно сдвинула на: " + defaultTime);
        System.out.println();
        
        System.out.println("создание со строгой политикой (наш подход):");
        try {
            scheduler.scheduleClassStrict(missingTime, zone);
        } catch (IllegalArgumentException e) {
            System.out.println("ошибка планирования: " + e.getMessage());
        }
        System.out.println();
        
        ZonedDateTime beforeDst = ZonedDateTime.of(2024, 3, 30, 2, 30, 0, 0, zone);
        System.out.println("за день до перевода часов: " + beforeDst);
        
        ZonedDateTime afterDay = scheduler.addLogicalDay(beforeDst);
        System.out.println("добавление 1 дня (сохраняет локальное время, прошло 23 часа): " + afterDay);
        
        ZonedDateTime after24Hours = scheduler.addPhysicalHours(beforeDst, 24);
        System.out.println("добавление 24 часов (строго по таймлайну, локальное время сдвинулось): " + after24Hours);
    }
}
