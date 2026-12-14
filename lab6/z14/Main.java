import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        Money price1 = new Money(new BigDecimal("100.00"), "USD");
        Money price2 = new Money(new BigDecimal("50.00"), "USD");
        Money eurPrice = new Money(new BigDecimal("10.00"), "EUR");

        System.out.println("сложение: " + price1.add(price2));
        System.out.println("вычитание: " + price1.subtract(price2));
        
        System.out.println("скидка 15%: " + price1.percentage(new BigDecimal("15")));

        Money allocationTotal = new Money(new BigDecimal("10.00"), "USD");
        Money[] allocated = allocationTotal.allocate(3);
        System.out.println("распределение 10.00 USD на 3 части:");
        for (int i = 0; i < allocated.length; i++) {
            System.out.println("часть " + (i + 1) + ": " + allocated[i]);
        }

        Money a = new Money(new BigDecimal("10.0"), "USD");
        Money b = new Money(new BigDecimal("10.00"), "USD");
        System.out.println("равенство 10.0 и 10.00: " + a.equals(b));

        try {
            price1.add(eurPrice);
        } catch (IllegalArgumentException e) {
            System.out.println("ошибка: " + e.getMessage());
        }
    }
}
