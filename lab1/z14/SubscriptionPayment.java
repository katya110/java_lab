public class SubscriptionPayment implements Payment {
    private final int monthlyFee;

    public SubscriptionPayment(int monthlyFee) {
        this.monthlyFee = monthlyFee;
    }

    @Override
    public String calculate(int hours) {
        return monthlyFee + " руб/мес";
    }
}