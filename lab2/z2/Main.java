import java.io.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("1) неверный аргумент метода");
        try {
            AgeValidator.setAge(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("unchecked: " + e.getMessage());
        }

        System.out.println("\n2) отсутствующий файл");
        try {
            FileReader.readFile("missing.txt");
        } catch (FileNotFoundException e) {
            System.out.println("checked: " + e.getMessage());
        }

        System.out.println("\n3) нарушение состояния");
        try {
            StateChecker.invalidState();
        } catch (IllegalStateException e) {
            System.out.println("unchecked: " + e.getMessage());
        }

        System.out.println("\n4) сетевой отказ");
        try {
            NetworkClient.connectToServer();
        } catch (IOException e) {
            System.out.println("checked: " + e.getMessage());
        }

        System.out.println("\n5) ошибка конфигурации");
        try {
            ConfigLoader.loadConfig();
        } catch (ConfigurationException e) {
            System.out.println("checked: " + e.getMessage());
        }

        System.out.println("\n6) недостаток памяти");
        try {
            MemoryAllocator.allocateMemory();
        } catch (OutOfMemoryError e) {
            System.out.println("невозможно восстановить: " + e.getMessage());
        }

        System.out.println("\n7) null аргумент");
        try {
            NullProcessor.processNull(null);
        } catch (NullPointerException e) {
            System.out.println("unchecked: " + e.getMessage());
        }

        System.out.println("\n8) деление на ноль");
        try {
            Calculator.divide(10, 0);
        } catch (ArithmeticException e) {
            System.out.println("unchecked: " + e.getMessage());
        }

        System.out.println("\n9) неверный индекс массива");
        try {
            ArrayAccessor.accessArray(100);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("unchecked: " + e.getMessage());
        }

        System.out.println("\n10) класс не найден");
        try {
            ClassFinder.loadClass();
        } catch (ClassNotFoundException e) {
            System.out.println("checked: " + e.getMessage());
        }
    }
}
