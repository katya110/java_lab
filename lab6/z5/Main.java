import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        BigDecimalAnalyzer analyzer = new BigDecimalAnalyzer();

        BigDecimal fromDouble = analyzer.createFromDouble(0.1);
        BigDecimal fromValueOf = analyzer.createFromValueOf(0.1);
        BigDecimal fromString = analyzer.createFromString("0.1");

        System.out.println("результат new BigDecimal(0.1): " + fromDouble);
        System.out.println("результат BigDecimal.valueOf(0.1): " + fromValueOf);
        System.out.println("результат new BigDecimal(\"0.1\"): " + fromString);

        System.out.println();

        BigDecimal totalDouble = analyzer.calculateTotal(fromDouble, 3);
        BigDecimal totalString = analyzer.calculateTotal(fromString, 3);

        System.out.println("стоимость 3 курсов (через double): " + totalDouble);
        System.out.println("стоимость 3 курсов (через строку): " + totalString);
    }
}
