public class Main {
    public static void main(String[] args) {
        PipelineProcessor processor = new PipelineProcessor();
        
        System.out.println("запуск пайплайна:");
        try {
            processor.executeBrokenPipeline();
        } catch (IllegalStateException e) {
            System.out.println("ошибка перехвачена: " + e.getMessage());
        }
        System.out.println("работа программы продолжается безопасно.");
    }
}
