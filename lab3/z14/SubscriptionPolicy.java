public class SubscriptionPolicy implements PaymentPolicy {
    @Override
    public String getPaymentDescription() {
        return "По подписке";
    }
}
