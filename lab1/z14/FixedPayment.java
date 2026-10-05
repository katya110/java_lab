public class FixedPayment implements Payment {
    private final int price;

    public FixedPayment(int price) {
        this.price = price;
    }

    @Override
    public String calculate(int hours) {
        return price + " руб";
    }
}