public class Main {
    public static void main(String args[]) {
        System.out.println("1) переопределение с @Override");
        BaseProcessor p1 = new TextProcessor();
        System.out.println(p1.process("hello"));

        System.out.println("2) ковариантный возвращаемый тип");
        TextProcessor p2 = new TextProcessor();
        TextProcessor child = p2.create();
        System.out.println("создан: " + child.getClass().getSimpleName());

        System.out.println("3) расширение доступа");
        p1.reset();

        System.out.println("4) перегрузка");
        BaseProcessor p3 = new TextProcessor();
        p3.transform("data");
    }
}