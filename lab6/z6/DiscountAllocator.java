import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

public class DiscountAllocator {

    public List<BigDecimal> allocate(BigDecimal totalDiscount, List<Item> items, RoundingMode mode) {
        BigDecimal totalPrice = BigDecimal.ZERO;
        for (Item item : items) {
            totalPrice = totalPrice.add(item.getPrice());
        }

        List<BigDecimal> discounts = new ArrayList<>();
        BigDecimal sumAllocated = BigDecimal.ZERO;

        for (Item item : items) {
            BigDecimal part = totalDiscount.multiply(item.getPrice())
                                           .divide(totalPrice, 2, mode);
            discounts.add(part);
            sumAllocated = sumAllocated.add(part);
        }

        BigDecimal remainder = totalDiscount.subtract(sumAllocated);
        BigDecimal penny = new BigDecimal("0.01");

        int index = 0;
        while (remainder.compareTo(BigDecimal.ZERO) > 0) {
            discounts.set(index, discounts.get(index).add(penny));
            remainder = remainder.subtract(penny);
            index = (index + 1) % discounts.size();
        }

        while (remainder.compareTo(BigDecimal.ZERO) < 0) {
            discounts.set(index, discounts.get(index).subtract(penny));
            remainder = remainder.add(penny);
            index = (index + 1) % discounts.size();
        }

        return discounts;
    }
}
