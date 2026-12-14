import java.util.*;

public class CourseSynchronized {
    private final String id;
    private final int capacity;
    private final Set<String> enrolled = new HashSet<>();

    public CourseSynchronized(String id, int capacity) {
        this.id = id;
        this.capacity = capacity;
    }

    public synchronized EnrollmentResult enroll(Student s) {
        if (enrolled.contains(s.id())) return EnrollmentResult.ALREADY_ENROLLED;
        if (enrolled.size() >= capacity) return EnrollmentResult.CAPACITY_FULL;
        enrolled.add(s.id());
        return EnrollmentResult.OK;
    }

    public synchronized int size() { return enrolled.size(); }
    public synchronized Set<String> getEnrolled() { return new HashSet<>(enrolled); }
    public String getId() { return id; }
}
