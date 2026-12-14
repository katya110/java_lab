public class Main {
    public static void main(String[] args) {
        EnrollmentResult[] results = {
            new Accepted(),
            new Rejected("Недостаточно баллов"),
            new WaitListed(3),
            new ReviewPending()
        };
        
        for (EnrollmentResult r : results) {
            System.out.println(Processor.handle(r));
        }
    }
}
