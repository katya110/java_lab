public class Main {
    public static void main(String args[]) {
        Student good = new Student("Ева", 20, 5, 4.5);
        Student young = new Student("Вика", 16, 1, 3.0);
        Student weak = new Student("Дима", 22, 4, 2.5);

        Course java = new Course("Java", 30, 10, 3, "утро");
        Course python = new Course("C", 20, 20, 2, "вечер");

        EnrollmentRule strict = new AllOfRule(
            new AgeRule(18),
            new PrerequisiteRule(),
            new CapacityRule(),
            new GpaRule(3.0)
        );

        EnrollmentRule flexible = new AnyOfRule(
            new GpaRule(4.0),
            new PrerequisiteRule()
        );

        EnrollmentRule withSchedule = new AllOfRule(
            new AgeRule(18),
            new CapacityRule(),
            new ScheduleRule("утро")
        );

        System.out.println("1) строгие правила (все должны пройти)");
        EnrollmentService s1 = new EnrollmentService(strict);
        s1.enroll(good, java);
        s1.enroll(young, java);
        s1.enroll(weak, java);

        System.out.println("\n2) гибкие правила (хотя бы одно)");
        EnrollmentService s2 = new EnrollmentService(flexible);
        s2.enroll(good, python);
        s2.enroll(young, python);
        s2.enroll(weak, python);

        System.out.println("\n3) с проверкой расписания");
        EnrollmentService s3 = new EnrollmentService(withSchedule);
        s3.enroll(good, java);
        s3.enroll(good, python);
    }
}