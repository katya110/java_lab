import java.util.ArrayList;
import java.util.List;
import java.util.random.RandomGenerator;

public class DataSampler {
    private final RandomGenerator random;

    public DataSampler(RandomGenerator random) {
        this.random = random;
    }

    public SampleResult generate(int size, double minBound, double maxBound) {
        List<Double> data = new ArrayList<>();
        double currentMin = Double.MAX_VALUE;
        double currentMax = -Double.MAX_VALUE;

        for (int i = 0; i < size; i++) {
            double rawValue = random.nextDouble(minBound, maxBound);
            double rounded = Math.round(rawValue * 100.0) / 100.0;
            
            data.add(rounded);
            currentMin = Math.min(currentMin, rounded);
            currentMax = Math.max(currentMax, rounded);
        }

        return new SampleResult(data, currentMin, currentMax);
    }
}
