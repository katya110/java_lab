public class Main {
    public static void main(String[] args) {
        ReportGenerator generator = new ReportGenerator();
        int iterations = 10000;

        long start = System.nanoTime();
        generator.generateWithConcat(iterations);
        long concatTime = (System.nanoTime() - start) / 1_000_000;

        start = System.nanoTime();
        generator.generateWithBuilder(iterations);
        long builderTime = (System.nanoTime() - start) / 1_000_000;

        System.out.println("сборка " + iterations + " строк через оператор + заняла: " + concatTime + " мс");
        System.out.println("сборка " + iterations + " строк через stringbuilder заняла: " + builderTime + " мс");
    }
}
