public class Course {
    private final String name;
    private final CourseFormat format;
    private final PaymentPolicy payment;

    public Course(String name, CourseFormat format, PaymentPolicy payment) {
        this.name = name;
        this.format = format;
        this.payment = payment;
    }

    public void showInfo() {
        System.out.println("Курс: " + name + " | Формат: " + format.getFormatDescription() + " | Оплата: " + payment.getPaymentDescription());
    }
}
