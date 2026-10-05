public class Course {
    private final String title;
    private final Format format;
    private final Payment payment;

    public Course(String title, Format format, Payment payment) {
        this.title = title;
        this.format = format;
        this.payment = payment;
    }

    public void printInfo(int hours) {
        System.out.println(title + " (" + format.describe() + ") — " + payment.calculate(hours));
    }
}