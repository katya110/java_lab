import java.util.List;

public class SampleResult {
    private final List<Double> data;
    private final double min;
    private final double max;

    public SampleResult(List<Double> data, double min, double max) {
        this.data = data;
        this.min = min;
        this.max = max;
    }

    public void print() {
        System.out.println("сгенерированная выборка: " + data);
        System.out.println("расчетный минимум: " + min);
        System.out.println("расчетный максимум: " + max);
    }
}
