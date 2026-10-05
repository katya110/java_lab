public class Student {
    private final String name;
    private final int age;
    private final int completedCourses;

    public Student(String name, int age, int completedCourses) {
        this.name = name;
        this.age = age;
        this.completedCourses = completedCourses;
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public int getCompletedCourses() { return completedCourses; }
}