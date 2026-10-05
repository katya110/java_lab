public class Course {
    public enum Status { OPEN, CLOSED }

    private final String id;
    private Status status;
    private int capacity;
    private int enrolled;
    private int requiredPrereq;

    public Course(String id, Status status, int capacity, int enrolled, int requiredPrereq) {
        this.id = id;
        this.status = status;
        this.capacity = capacity;
        this.enrolled = enrolled;
        this.requiredPrereq = requiredPrereq;
    }

    public String getId() { return id; }
    public Status getStatus() { return status; }
    public int getCapacity() { return capacity; }
    public int getEnrolled() { return enrolled; }
    public int getRequiredPrereq() { return requiredPrereq; }
}
