import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Item item1 = new Item("курс java", new BigDecimal("100.00"));
        Item item2 = new Item("курс spring", new BigDecimal("100.00"));
        Item item3 = new Item("курс sql", new BigDecimal("100.00"));

        List<Item> items = Arrays.asList(item1, item2, item3);
        BigDecimal totalDiscount = new BigDecimal("10.00");
        
        DiscountAllocator allocator = new DiscountAllocator();
        
        List<BigDecimal> discounts = allocator.allocate(totalDiscount, items, RoundingMode.DOWN);
        
        System.out.println("общая скидка для распределения: " + totalDiscount);
        
        BigDecimal sum = BigDecimal.ZERO;
        for (int i = 0; i < items.size(); i++) {
            System.out.println("позиция: " + items.get(i).getName() + " -> скидка: " + discounts.get(i));
            sum = sum.add(discounts.get(i));
        }
        
        System.out.println("итого распределено после корректировки копеек: " + sum);
        System.out.println("целевая скидка и реальная совпали: " + sum.equals(totalDiscount));
    }
}
