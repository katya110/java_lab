public class Main {
    public static void main(String[] args) {
        Result<String> stringResult = Result.success("Java");
        System.out.println(stringResult);
        System.out.println("Значение: " + stringResult.getValue());

        Result<Integer> intResult = Result.success(42);
        System.out.println(intResult);
        System.out.println("Значение: " + intResult.getValue());

        Result<String> errorResult = Result.failure("Сбой сети");
        System.out.println(errorResult);
        System.out.println("Текст ошибки: " + errorResult.getError());
    }
}
