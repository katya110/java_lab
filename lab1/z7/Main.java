public class Main {
    public static void main(String[] args) {
        TextWriter base = new SimpleWriter();

        System.out.println("1) сначала верхний регистр, потом теги");
        TextWriter order1 = new TagWriter(new UpperWriter(base));
        System.out.println(order1.write("hello"));

        System.out.println("2) сначала теги, потом верхний регистр");
        TextWriter order2 = new UpperWriter(new TagWriter(base));
        System.out.println(order2.write("hello"));
    }
}