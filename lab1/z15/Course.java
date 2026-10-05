public class Course {
    private final String title;
    private final int capacity;
    private final int enrolled;
    private final int requiredPrereq;
    private final String schedule;

    public Course(String title, int capacity, int enrolled, int requiredPrereq, String schedule) {
        this.title = title;
        this.capacity = capacity;
        this.enrolled = enrolled;
        this.requiredPrereq = requiredPrereq;
        this.schedule = schedule;
    }

    public String getTitle() { return title; }
    public int getCapacity() { return capacity; }
    public int getEnrolled() { return enrolled; }
    public int getRequiredPrereq() { return requiredPrereq; }
    public String getSchedule() { return schedule; }
}