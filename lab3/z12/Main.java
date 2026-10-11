import java.util.List;

public class Main {
    public static void main(String[] args) {
        Repository<String, Course> repo = new InMemoryRepository<>();

        repo.save("CS101", new Course("Java", 40));
        repo.save("CS102", new Course("Python", 30));
        repo.save("CS103", new Course("C++", 50));

        System.out.println("Поиск по ID: " + repo.findById("CS102"));
        System.out.println("Все курсы: " + repo.findAll());

        repo.save("CS101", new Course("Java Advanced", 60));
        System.out.println("Повторный save (перезапись): " + repo.findById("CS101"));

        repo.deleteById("CS103");
        System.out.println("После удаления CS103: " + repo.findAll());

        System.out.println("Поиск несуществующего: " + repo.findById("CS999"));

        List<Course> all = repo.findAll();
        try {
            all.add(new Course("Go", 20));
        } catch (UnsupportedOperationException e) {
            System.out.println("Внешний список неизменяем: " + e.getClass().getSimpleName());
        }

        try {
            repo.save(null, new Course("X", 1));
        } catch (IllegalArgumentException e) {
            System.out.println("Защита от null ID: " + e.getMessage());
        }
    }
}
