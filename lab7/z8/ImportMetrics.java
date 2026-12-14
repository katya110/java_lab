import java.util.List;

public class ImportMetrics {
    private final int processedLines;
    private final int totalErrors;
    private final List<String> topErrors;
    private final boolean aborted;

    public ImportMetrics(int processedLines, int totalErrors, List<String> topErrors, boolean aborted) {
        this.processedLines = processedLines;
        this.totalErrors = totalErrors;
        this.topErrors = topErrors;
        this.aborted = aborted;
    }

    public void print() {
        System.out.println("обработано строк: " + processedLines);
        System.out.println("всего ошибок: " + totalErrors);
        System.out.println("импорт прерван досрочно: " + aborted);
        System.out.println("список первых ошибок:");
        for (String err : topErrors) {
            System.out.println(" - " + err);
        }
    }
}
