public class Main {
    public static void main(String[] args) {
        System.out.println("1) writable: сохранение и чтение");
        WritableRepository<Course> writable = new InMemoryCourseRepository();
        writable.save(new Course("c1", "Java"));
        writable.save(new Course("c2", "Python"));
        System.out.println("найдено по id: " + writable.find("c1").getTitle());
        System.out.println("всего записей: " + writable.findAll().size());
        
        System.out.println("\n2) read-only: только чтение");
        ReadableRepository<Course> readOnly = new ReadOnlyCourseRepository(writable.findAll());
        System.out.println("найдено по id: " + readOnly.find("c2").getTitle());
        System.out.println("всего записей: " + readOnly.findAll().size());
        
        System.out.println("\n3) попытка удалить через writable");
        writable.delete("c1");
        System.out.println("осталось записей: " + writable.findAll().size());
    }
}