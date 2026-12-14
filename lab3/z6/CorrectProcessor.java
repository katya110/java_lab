public class CorrectProcessor extends TaskProcessor {
    @Override
    public String processData(Object data) {
        System.out.println("CorrectProcessor: обработка Object (правильное переопределение)");
        return String.valueOf(data);
    }
}
