import java.util.List;

public class DurationAggregator {

    public CourseDuration calculateTotalCorrectly(List<CourseDuration> durations) {
        CourseDuration identity = new CourseDuration(0);
        return durations.stream()
                .reduce(identity, CourseDuration::add);
    }

    public CourseDuration calculateTotalIncorrectly(List<CourseDuration> durations) {
        CourseDuration brokenIdentity = new CourseDuration(10);
        return durations.stream()
                .reduce(brokenIdentity, CourseDuration::add);
    }

    public CourseDuration calculateParallelIncorrectly(List<CourseDuration> durations) {
        CourseDuration brokenIdentity = new CourseDuration(10);
        return durations.stream()
                .parallel()
                .reduce(brokenIdentity, CourseDuration::add);
    }
}
