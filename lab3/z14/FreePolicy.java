public class FreePolicy implements PaymentPolicy {
    @Override
    public String getPaymentDescription() {
        return "Бесплатно";
    }
}
