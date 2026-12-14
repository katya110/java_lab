import java.util.Random;
import java.util.random.RandomGenerator;

public class Main {
    public static void main(String[] args) {
        RandomGenerator testRandom = new Random(12345);
        DataSampler testSampler = new DataSampler(testRandom);
        
        System.out.println("тестовый запуск (строго детерминированный источник с сидом):");
        SampleResult testResult1 = testSampler.generate(5, 10.0, 50.0);
        testResult1.print();
        
        System.out.println();
        System.out.println("повторный тестовый запуск с тем же сидом (пересоздание источника):");
        RandomGenerator testRandom2 = new Random(12345);
        DataSampler testSampler2 = new DataSampler(testRandom2);
        SampleResult testResult2 = testSampler2.generate(5, 10.0, 50.0);
        testResult2.print();
        
        System.out.println();
        System.out.println("продуктовый запуск (случайный источник от ос):");
        RandomGenerator prodRandom = RandomGenerator.getDefault();
        DataSampler prodSampler = new DataSampler(prodRandom);
        SampleResult prodResult = prodSampler.generate(5, 10.0, 50.0);
        prodResult.print();
    }
}
