import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.*;

public class CourseAtomic {
    private final String id;
    private final int capacity;
    private final AtomicInteger count = new AtomicInteger(0);
    private final ConcurrentHashMap<String, Boolean> enrolled = new ConcurrentHashMap<>();

    public CourseAtomic(String id, int capacity) {
        this.id = id;
        this.capacity = capacity;
    }

    public EnrollmentResult enroll(Student s) {
        if (enrolled.putIfAbsent(s.id(), Boolean.TRUE) != null) {
            return EnrollmentResult.ALREADY_ENROLLED;
        }
        int prev = count.getAndIncrement();
        if (prev >= capacity) {
            enrolled.remove(s.id());
            count.decrementAndGet();
            return EnrollmentResult.CAPACITY_FULL;
        }
        return EnrollmentResult.OK;
    }

    public int size() { return count.get(); }
    public Set<String> getEnrolled() { return new HashSet<>(enrolled.keySet()); }
    public String getId() { return id; }
}
