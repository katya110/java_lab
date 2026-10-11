import java.util.LinkedList;
import java.util.NoSuchElementException;
import java.util.Queue;

public class Waitlist {
    private Queue<Course> queue = new LinkedList<>();

    public void addCourse(Course course) {
        queue.add(course);
        System.out.println("Добавлен (add): " + course);
    }

    public void offerCourse(Course course) {
        boolean ok = queue.offer(course);
        System.out.println("Добавлен (offer): " + course + ", результат: " + ok);
    }

    public void showNext() {
        Course next = queue.peek();
        System.out.println("Следующий (peek): " + next);
    }

    public void showNextOrThrow() {
        try {
            Course next = queue.element();
            System.out.println("Следующий (element): " + next);
        } catch (NoSuchElementException e) {
            System.out.println("element() на пустой очереди: " + e.getClass().getSimpleName());
        }
    }

    public void takeNext() {
        Course next = queue.poll();
        System.out.println("Извлечён (poll): " + next);
    }

    public void takeNextOrThrow() {
        try {
            Course next = queue.remove();
            System.out.println("Извлечён (remove): " + next);
        } catch (NoSuchElementException e) {
            System.out.println("remove() на пустой очереди: " + e.getClass().getSimpleName());
        }
    }

    public void showSize() {
        System.out.println("Размер очереди: " + queue.size());
    }
}
