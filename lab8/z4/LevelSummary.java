public class LevelSummary {
    private final long count;
    private final double averageDuration;

    public LevelSummary(long count, double averageDuration) {
        this.count = count;
        this.averageDuration = averageDuration;
    }

    @Override
    public String toString() {
        return "количество: " + count + ", среднее время: " + averageDuration + "ч";
    }
}
