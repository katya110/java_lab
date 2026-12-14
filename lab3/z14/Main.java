public class Main {
    public static void main(String[] args) {
        Course c1 = new Course("Базовый Java", new OnlineFormat(), new FreePolicy());
        Course c2 = new Course("Архитектура ПО", new ClassroomFormat(), new FixedPolicy());
        
        // Демонстрация добавления новых вариантов
        Course c3 = new Course("Проектирование VR", new VrFormat(), new InstallmentPolicy());

        c1.showInfo();
        c2.showInfo();
        c3.showInfo();
    }
}
