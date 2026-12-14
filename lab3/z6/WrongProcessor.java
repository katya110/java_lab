public class WrongProcessor extends TaskProcessor {
    public Object processData(String data) {
        System.out.println("WrongProcessor: обработка String (случайная перегрузка)");
        return data;
    }
}
