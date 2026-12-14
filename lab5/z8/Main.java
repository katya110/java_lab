import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(42, 15, 99, 7);
        System.out.println("Исходный список чисел: " + numbers);
        System.out.println("-> Максимальное число: " + MathUtils.max(numbers));
        System.out.println();

        List<String> strings = Arrays.asList("Apple", "Orange", "Banana");
        System.out.println("Исходный список строк: " + strings);
        System.out.println("-> Максимальная строка (по алфавиту): " + MathUtils.max(strings));
        System.out.println();

        List<Money> wallets = Arrays.asList(
            new Money(100),
            new Money(500),
            new Money(250)
        );
        System.out.println("Исходный список кошельков: " + wallets);
        System.out.println("-> Максимальная сумма: " + MathUtils.max(wallets));
    }
}
