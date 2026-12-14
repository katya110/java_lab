public class InstallmentPolicy implements PaymentPolicy {
    @Override
    public String getPaymentDescription() {
        return "В рассрочку";
    }
}
