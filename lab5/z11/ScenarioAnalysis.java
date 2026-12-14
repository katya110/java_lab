public class ScenarioAnalysis {
    private final String name;
    private final String interfaceName;
    private final String implementation;
    private final String complexity;
    private final String memoryAndOrderCost;

    public ScenarioAnalysis(String name, String interfaceName, String implementation, String complexity, String memoryAndOrderCost) {
        this.name = name;
        this.interfaceName = interfaceName;
        this.implementation = implementation;
        this.complexity = complexity;
        this.memoryAndOrderCost = memoryAndOrderCost;
    }

    public void print() {
        System.out.println("Сценарий: " + name);
        System.out.println("Интерфейс: " + interfaceName);
        System.out.println("Реализация: " + implementation);
        System.out.println("Сложность главных операций: " + complexity);
        System.out.println("Цена памяти/порядка: " + memoryAndOrderCost);
        System.out.println();
    }
}
