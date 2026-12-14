public class Main {
    public static void main(String[] args) {
        System.out.println("Сценарий 1: Корректный план");
        CourseScheduler<String> scheduler1 = new CourseScheduler<>();
        scheduler1.addDependency("Java Core", "Basics");
        scheduler1.addDependency("Spring", "Java Core");
        scheduler1.addDependency("Database", "Basics");
        System.out.println("Порядок изучения: " + scheduler1.findSchedule());

        System.out.println();
        System.out.println("Сценарий 2: Циклическая зависимость");
        CourseScheduler<String> scheduler2 = new CourseScheduler<>();
        scheduler2.addDependency("A", "C");
        scheduler2.addDependency("B", "A");
        scheduler2.addDependency("C", "B");
        
        try {
            scheduler2.findSchedule();
        } catch (IllegalStateException e) {
            System.out.println("Ошибка планирования: " + e.getMessage());
        }
    }
}
