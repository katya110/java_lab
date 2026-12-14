import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.Period;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class Main {
    public static void main(String[] args) {
        ZoneId orgZone = ZoneId.of("Europe/Zurich");
        ZoneId tokyoZone = ZoneId.of("Asia/Tokyo");
        
        ZonedDateTime firstClass = ZonedDateTime.of(2024, 2, 29, 10, 0, 0, 0, orgZone);
        Period interval = Period.ofMonths(1);
        
        Money basePrice = new Money(new BigDecimal("100.00"), "EUR");
        Money earlyPrice = new Money(new BigDecimal("80.00"), "EUR");
        Instant deadline = Instant.parse("2024-02-20T23:59:59Z");
        
        Webinar webinar = new Webinar(firstClass, 3, interval, basePrice, earlyPrice, deadline);
        CourseHub hub = new CourseHub();
        
        System.out.println("расписание занятий для студента из токио:");
        webinar.printSchedule(tokyoZone);
        System.out.println();
        
        Instant earlyPurchase = Instant.parse("2024-02-15T12:00:00Z");
        Money earlyPayment = hub.processPurchase(webinar, earlyPurchase);
        System.out.println("покупка до дедлайна (early-bird): " + earlyPayment);
        
        Instant latePurchase = Instant.parse("2024-02-25T12:00:00Z");
        Money latePayment = hub.processPurchase(webinar, latePurchase);
        System.out.println("покупка после дедлайна (базовая): " + latePayment);
        System.out.println();
        
        LocalDate cancelDay = LocalDate.of(2024, 3, 29);
        Money refund = hub.processRefund(webinar, earlyPayment, cancelDay, tokyoZone);
        System.out.println("отмена " + cancelDay + " (осталось 2 занятия из 3)");
        System.out.println("сумма к возврату: " + refund);
    }
}
