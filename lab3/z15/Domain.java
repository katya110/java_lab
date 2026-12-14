import java.util.Set;

record Student(String name, int age, Set<String> courses) {}
record Course(String id, int currentEnrolled, int capacity, String prereq) {}
