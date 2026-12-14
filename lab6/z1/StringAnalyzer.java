public class StringAnalyzer {

    public void analyze() {
        String literal1 = "java";
        String literal2 = "java";
        String newObject = new String("java");
        
        String compileTime = "ja" + "va";
        
        String part = "ja";
        String runtime = part + "va";
        
        String interned = runtime.intern();

        System.out.println("Сравнение по ссылкам в памяти (оператор ==):");
        System.out.println("Литерал vs Литерал:                   " + (literal1 == literal2));
        System.out.println("Литерал vs Вызов конструктора (new):  " + (literal1 == newObject));
        System.out.println("Литерал vs Сборка на этапе компиляции:" + (literal1 == compileTime));
        System.out.println("Литерал vs Сборка во время выполнения:" + (literal1 == runtime));
        System.out.println("Литерал vs Строка после .intern():    " + (literal1 == interned));

        System.out.println();
        System.out.println("Сравнение по значению текста (метод .equals()):");
        System.out.println("Литерал vs Вызов конструктора (new):  " + literal1.equals(newObject));
        System.out.println("Литерал vs Сборка во время выполнения:" + literal1.equals(runtime));
    }
}
