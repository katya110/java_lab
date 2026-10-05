public class PayPerUsePayment implements Payment {
    private final int pricePerHour;

    public PayPerUsePayment(int pricePerHour) {
        this.pricePerHour = pricePerHour;
    }

    @Override
    public String calculate(int hours) {
        return (pricePerHour * hours) + " руб";
    }
}