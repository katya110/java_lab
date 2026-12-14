import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public class Money {
    private final BigDecimal amount;
    private final String currency;
    private static final RoundingMode DEFAULT_ROUNDING = RoundingMode.HALF_EVEN;

    public Money(BigDecimal amount, String currency) {
        if (amount == null || currency == null || currency.isBlank()) {
            throw new IllegalArgumentException("сумма и валюта обязательны");
        }
        this.amount = amount.setScale(2, DEFAULT_ROUNDING);
        this.currency = currency.toUpperCase();
    }

    private void checkCurrency(Money other) {
        if (!this.currency.equals(other.currency)) {
            throw new IllegalArgumentException("смешение валют: " + this.currency + " и " + other.currency);
        }
    }

    public Money add(Money other) {
        checkCurrency(other);
        return new Money(this.amount.add(other.amount), this.currency);
    }

    public Money subtract(Money other) {
        checkCurrency(other);
        return new Money(this.amount.subtract(other.amount), this.currency);
    }

    public Money percentage(BigDecimal percent) {
        BigDecimal fraction = percent.divide(new BigDecimal("100"), 4, DEFAULT_ROUNDING);
        BigDecimal newAmount = this.amount.multiply(fraction);
        return new Money(newAmount, this.currency);
    }

    public Money[] allocate(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("количество долей должно быть больше 0");
        }
        
        Money[] result = new Money[n];
        BigDecimal total = this.amount;
        BigDecimal divisor = BigDecimal.valueOf(n);
        
        BigDecimal baseShare = total.divide(divisor, 2, RoundingMode.DOWN);
        Money baseMoney = new Money(baseShare, this.currency);
        
        BigDecimal allocatedSum = baseShare.multiply(divisor);
        BigDecimal remainder = total.subtract(allocatedSum);
        
        BigDecimal penny = new BigDecimal("0.01");
        
        for (int i = 0; i < n; i++) {
            if (remainder.compareTo(BigDecimal.ZERO) > 0) {
                result[i] = new Money(baseShare.add(penny), this.currency);
                remainder = remainder.subtract(penny);
            } else {
                result[i] = baseMoney;
            }
        }
        
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Money money = (Money) o;
        return amount.compareTo(money.amount) == 0 && currency.equals(money.currency);
    }

    @Override
    public int hashCode() {
        return Objects.hash(amount.stripTrailingZeros(), currency);
    }

    @Override
    public String toString() {
        return amount + " " + currency;
    }
}
