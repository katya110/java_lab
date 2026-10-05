public class Student {
    private final String name;
    private final int age;
    private final int completedCourses;
    private final double gpa;

    public Student(String name, int age, int completedCourses, double gpa) {
        this.name = name;
        this.age = age;
        this.completedCourses = completedCourses;
        this.gpa = gpa;
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public int getCompletedCourses() { return completedCourses; }
    public double getGpa() { return gpa; }
}