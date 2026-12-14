public class Main {
    public static void main(String[] args) {
        Course course = new Course("Основы разработки на Java", 40, "Изучение основных классов");
        
        CourseFormatter[] formatters = {
            new BriefCourseFormatter(),
            new DetailedCourseFormatter(),
            new CsvCourseFormatter()
        };
        
        for (CourseFormatter formatter : formatters) {
            System.out.println(formatter.format(course));
        }
    }
}
