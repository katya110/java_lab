public class FreePayment implements Payment {
    @Override
    public String calculate(int hours) {
        return "бесплатно";
    }
}