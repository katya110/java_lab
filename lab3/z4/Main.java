public class Main {
    public static void main(String[] args) {
        Waitlist waitlist = new Waitlist();

        waitlist.addCourse(new Course("Java", 40));
        waitlist.offerCourse(new Course("Python", 30));
        waitlist.addCourse(new Course("C++", 50));
        waitlist.showSize();

        waitlist.showNext();
        waitlist.takeNext();
        waitlist.showSize();

        waitlist.takeNext();
        waitlist.takeNext();
        waitlist.showSize();

        waitlist.takeNext();
        waitlist.showNext();

        waitlist.takeNextOrThrow();
        waitlist.showNextOrThrow();
    }
}
