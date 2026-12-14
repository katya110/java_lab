import java.math.BigDecimal;

public class BigDecimalAnalyzer {
    
    public BigDecimal createFromDouble(double value) {
        return new BigDecimal(value);
    }

    public BigDecimal createFromValueOf(double value) {
        return BigDecimal.valueOf(value);
    }

    public BigDecimal createFromString(String value) {
        return new BigDecimal(value);
    }

    public BigDecimal calculateTotal(BigDecimal price, int quantity) {
        BigDecimal total = BigDecimal.ZERO;
        for (int i = 0; i < quantity; i++) {
            total = total.add(price);
        }
        return total;
    }
}
