public class Main {
    public static void main(String[] args) {
        System.out.println("Сценарий 1: Работа с ReadOnly репозиторием");
        CourseReader readOnlyRepo = new ReadOnlyCourseRepository();
        Course course1 = readOnlyRepo.getById("1");
        System.out.println("Успешно прочитан курс: " + course1.name());
        System.out.println("Внимание: Метод save() недоступен. Нарушение LSP предотвращено на этапе компиляции.");
        
        System.out.println();
        
        System.out.println("Сценарий 2: Работа с Mutable репозиторием");
        CourseRepository mutableRepo = new MutableCourseRepository();
        Course course2 = mutableRepo.getById("2");
        mutableRepo.save(new Course("2", "Продвинутый Java"));
    }
}
