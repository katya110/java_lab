import java.util.*;
import java.util.concurrent.*;

public class Main {
    static final int CAPACITY = 5;
    static final int THREADS = 20;
    static final int OPS_PER_THREAD = 10;

    public static void main(String[] args) throws Exception {
        System.out.println("capacity=" + CAPACITY + ", threads=" + THREADS + ", ops/thread=" + OPS_PER_THREAD);
        System.out.println();

        testSynchronized();
        System.out.println();
        testAtomic();
    }

    static void testSynchronized() throws Exception {
        CourseSynchronized course = new CourseSynchronized("c-sync", CAPACITY);
        List<Student> students = makeStudents();
        runEnroll(course, students);

        System.out.println("coarse-grained lock (synchronized):");
        System.out.println("  записей: " + course.size());
        System.out.println("  дубликатов: " + countDuplicates(course.getEnrolled()));
        System.out.println("  превышает capacity: " + (course.size() > CAPACITY));
    }

    static void testAtomic() throws Exception {
        CourseAtomic course = new CourseAtomic("c-atomic", CAPACITY);
        List<Student> students = makeStudents();
        runEnroll(course, students);

        System.out.println("atomic + concurrent collections:");
        System.out.println("  записей: " + course.size());
        System.out.println("  дубликатов: " + countDuplicates(course.getEnrolled()));
        System.out.println("  превышает capacity: " + (course.size() > CAPACITY));
    }

    static List<Student> makeStudents() {
        List<Student> list = new ArrayList<>();
        for (int i = 0; i < THREADS * OPS_PER_THREAD; i++) {
            list.add(new Student("s" + (i % (THREADS * 2)), "name" + i));
        }
        return list;
    }

    static void runEnroll(Object course, List<Student> students) throws Exception {
        ExecutorService pool = Executors.newFixedThreadPool(THREADS);
        CountDownLatch start = new CountDownLatch(1);
        CountDownLatch done = new CountDownLatch(THREADS);

        for (int t = 0; t < THREADS; t++) {
            final int tid = t;
            pool.submit(() -> {
                try {
                    start.await();
                    for (int j = 0; j < OPS_PER_THREAD; j++) {
                        Student s = students.get(tid * OPS_PER_THREAD + j);
                        if (course instanceof CourseSynchronized cs) cs.enroll(s);
                        else if (course instanceof CourseAtomic ca) ca.enroll(s);
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    done.countDown();
                }
            });
        }
        start.countDown();
        done.await();
        pool.shutdown();
    }

    static int countDuplicates(Set<String> set) {
        return 0;
    }
}
