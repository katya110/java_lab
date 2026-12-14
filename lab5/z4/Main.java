import java.util.ArrayDeque;
import java.util.NoSuchElementException;
import java.util.Queue;

public class Main {
    public static void main(String[] args) {
        Queue<String> waitlist = new ArrayDeque<>();

        waitlist.offer("Alice");
        waitlist.add("Bob");
        waitlist.offer("Charlie");

        System.out.println("Очередь ожидания: " + waitlist);

        System.out.println("Кто первый на очереди (element): " + waitlist.element());
        System.out.println("Кто первый на очереди (peek): " + waitlist.peek());

        System.out.println("Забираем из очереди (remove): " + waitlist.remove());
        System.out.println("Забираем из очереди (poll): " + waitlist.poll());
        System.out.println("Забираем из очереди (poll): " + waitlist.poll());

        System.out.println("Состояние очереди: пуста? " + waitlist.isEmpty());

        System.out.println("Просмотр пустой очереди (peek): " + waitlist.peek());
        System.out.println("Извлечение из пустой очереди (poll): " + waitlist.poll());

        try {
            waitlist.element();
        } catch (NoSuchElementException e) {
            System.out.println("Сбой при element() из пустой очереди: " + e.getClass().getSimpleName());
        }

        try {
            waitlist.remove();
        } catch (NoSuchElementException e) {
            System.out.println("Сбой при remove() из пустой очереди: " + e.getClass().getSimpleName());
        }
    }
}
