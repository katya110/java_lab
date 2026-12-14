public class CourseSummary {
    private final long count;
    private final int totalDuration;
    private final int minDuration;
    private final int maxDuration;

    public CourseSummary(long count, int totalDuration, int minDuration, int maxDuration) {
        this.count = count;
        this.totalDuration = totalDuration;
        this.minDuration = minDuration;
        this.maxDuration = maxDuration;
    }

    @Override
    public String toString() {
        return "курсов: " + count + 
               ", сумма: " + totalDuration + "ч" +
               ", мин: " + (minDuration == Integer.MAX_VALUE ? 0 : minDuration) + "ч" +
               ", макс: " + (maxDuration == Integer.MIN_VALUE ? 0 : maxDuration) + "ч";
    }
}
