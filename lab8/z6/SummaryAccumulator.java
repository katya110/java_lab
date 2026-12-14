public class SummaryAccumulator {
    private long count = 0;
    private int sum = 0;
    private int min = Integer.MAX_VALUE;
    private int max = Integer.MIN_VALUE;

    public void add(int duration) {
        this.count++;
        this.sum += duration;
        this.min = Math.min(this.min, duration);
        this.max = Math.max(this.max, duration);
    }

    public SummaryAccumulator merge(SummaryAccumulator other) {
        this.count += other.count;
        this.sum += other.sum;
        this.min = Math.min(this.min, other.min);
        this.max = Math.max(this.max, other.max);
        return this;
    }

    public CourseSummary toImmutableResult() {
        return new CourseSummary(count, sum, min, max);
    }
}
