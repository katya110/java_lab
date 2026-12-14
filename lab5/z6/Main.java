public class Main {
    public static void main(String[] args) {
        Result<String> textResult = Result.success("Текстовые данные загружены");
        Result<Integer> numberResult = Result.success(42);
        Result<Double> errorResult = Result.error("Сбой вычисления");

        System.out.println(textResult);
        System.out.println(numberResult);
        System.out.println(errorResult);

        System.out.println("Извлекаем текст: " + textResult.getData());
        System.out.println("Извлекаем число: " + numberResult.getData());
        System.out.println("Статус errorResult (isSuccess): " + errorResult.isSuccess());

        System.out.println("Compile-time защита включена: попытка textResult = numberResult вызовет ошибку компиляции");
    }
}
