import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;

public class CourseHub {
    
    public Money processPurchase(Webinar webinar, Instant purchaseTime) {
        return webinar.determinePrice(purchaseTime);
    }

    public Money processRefund(Webinar webinar, Money paidAmount, LocalDate cancelDate, ZoneId userZone) {
        int remaining = webinar.getRemainingClasses(cancelDate, userZone);
        return paidAmount.calculateRefund(remaining, webinar.getTotalClasses());
    }
}
