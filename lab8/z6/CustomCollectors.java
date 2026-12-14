import java.util.stream.Collector;

public class CustomCollectors {
    
    public static Collector<Integer, SummaryAccumulator, CourseSummary> toCourseSummary() {
        return Collector.of(
                SummaryAccumulator::new,
                SummaryAccumulator::add,
                SummaryAccumulator::merge,
                SummaryAccumulator::toImmutableResult
        );
    }
}
