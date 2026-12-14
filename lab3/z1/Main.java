public class Main {
    public static void main(String[] args) {
        Course course = new Course("Основы разработки на Java", 40, "Изучение основных классов и ООП");
        
        CourseFormatter formatter;

        formatter = new CompactCourseFormatter();
        System.out.println(formatter.format(course));
        
        formatter = new DetailedCourseFormatter();
        System.out.println(formatter.format(course));
    }
}
