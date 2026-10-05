public class Main {
    public static void main(String[] args) {
        Student young = new Student("Ева", 6, 2);
        Student old = new Student("Вика", 28, 5);
        Course full = new Course("Java", 30, 30);
        Course empty = new Course("C", 30, 10);

        System.out.println("1) проверка возраста (минимум 18 лет)");
        EnrollmentService ageService = new EnrollmentService(new AgePolicy(18));
        ageService.enroll(young, empty);
        ageService.enroll(old, empty);

        System.out.println("\n2) проверка предварительных требований (минимум 3 курса)");
        EnrollmentService prereqService = new EnrollmentService(new PrerequisitesPolicy(3));
        prereqService.enroll(young, empty);
        prereqService.enroll(old, empty);

        System.out.println("\n3) проверка вместимости");
        EnrollmentService capacityService = new EnrollmentService(new CapacityPolicy());
        capacityService.enroll(old, full);
        capacityService.enroll(old, empty);
    }
}