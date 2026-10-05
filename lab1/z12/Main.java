public class Main {
    public static void main(String[] args) {
        EnrollmentResult r1 = new Accepted("добро пожаловать");
        EnrollmentResult r2 = new Rejected("нет мест");
        EnrollmentResult r3 = new WaitListed(5);
        EnrollmentResult r4 = new Pending("на проверке");

        System.out.println(EnrollmentService.handleResult(r1));
        System.out.println(EnrollmentService.handleResult(r2));
        System.out.println(EnrollmentService.handleResult(r3));
        System.out.println(EnrollmentService.handleResult(r4));
    }
}