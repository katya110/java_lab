import java.time.Instant;
import java.time.ZoneId;

public class Main {
    public static void main(String[] args) {
        Instant exactMoment = Instant.parse("2026-11-25T15:00:00Z");
        Webinar webinar = new Webinar("глубокое погружение в java", exactMoment);
        
        TimeRenderer renderer = new TimeRenderer();

        System.out.println("абсолютный момент в базе данных (instant): " + webinar.getStartTime());
        System.out.println();
        
        ZoneId tokyoZone = ZoneId.of("Asia/Tokyo");
        ZoneId zurichZone = ZoneId.of("Europe/Zurich");
        ZoneId newYorkZone = ZoneId.of("America/New_York");

        System.out.println("отображение для пользователя в токио: " + renderer.renderForUser(webinar, tokyoZone));
        System.out.println("отображение для пользователя в цюрихе: " + renderer.renderForUser(webinar, zurichZone));
        System.out.println("отображение для пользователя в нью-йорке: " + renderer.renderForUser(webinar, newYorkZone));
        System.out.println();

        System.out.println("неявная привязка к зоне сервера (systemdefault): " + renderer.renderOnServerUnsafe(webinar));
    }
}
