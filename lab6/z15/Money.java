import java.math.BigDecimal;
import java.math.RoundingMode;

public class Money {
    private final BigDecimal amount;
    private final String currency;

    public Money(BigDecimal amount, String currency) {
        this.amount = amount.setScale(2, RoundingMode.HALF_EVEN);
        this.currency = currency.toUpperCase();
    }

    public Money calculateRefund(int remainingClasses, int totalClasses) {
        BigDecimal multiplier = BigDecimal.valueOf(remainingClasses);
        BigDecimal divisor = BigDecimal.valueOf(totalClasses);
        
        BigDecimal refundAmount = this.amount
                .multiply(multiplier)
                .divide(divisor, 2, RoundingMode.HALF_EVEN);
                
        return new Money(refundAmount, this.currency);
    }

    @Override
    public String toString() {
        return amount + " " + currency;
    }
}
