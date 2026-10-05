public class Main {
    public static void main(String[] args) {
        System.out.println("1) комбинации форматов и оплат");
        Course c1 = new Course("Java", new OnlineFormat(), new FreePayment());
        Course c2 = new Course("Python", new ClassroomFormat(), new FixedPayment(5000));
        Course c3 = new Course("SQL", new HybridFormat(), new SubscriptionPayment(990));

        c1.printInfo(20);
        c2.printInfo(30);
        c3.printInfo(15);

        System.out.println("\n2) добавление нового формата (Blended)");
        Course c4 = new Course("Kotlin", new BlendedFormat(), new FixedPayment(3000));
        c4.printInfo(25);

        System.out.println("\n3) добавление новой оплаты (PayPerUse)");
        Course c5 = new Course("Go", new OnlineFormat(), new PayPerUsePayment(100));
        c5.printInfo(40);
    }
}