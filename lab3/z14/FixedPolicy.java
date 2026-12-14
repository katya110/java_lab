public class FixedPolicy implements PaymentPolicy {
    @Override
    public String getPaymentDescription() {
        return "Фиксированная стоимость";
    }
}
