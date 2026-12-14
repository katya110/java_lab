public class Main {
    public static void main(String[] args) {
        EqualityChecker checker = new EqualityChecker();

        Integer small1 = 100;
        Integer small2 = 100;
        System.out.println("сравнение 100 и 100 (ссылки ==): " + checker.isSameReference(small1, small2));

        Integer large1 = 1000;
        Integer large2 = 1000;
        System.out.println("сравнение 1000 и 1000 (ссылки ==): " + checker.isSameReference(large1, large2));
        System.out.println("сравнение 1000 и 1000 (значения equals): " + checker.isSameValue(large1, large2));

        System.out.println();
        
        MathOperation math = new MathOperation();

        try {
            math.doubleValueImplicit(null);
        } catch (NullPointerException e) {
            System.out.println("сбой: неявный анбоксинг null привел к nullpointerexception");
        }

        int result = math.doubleValueExplicit(10);
        System.out.println("явный контракт с int выполнен, результат: " + result);
    }
}
