public class ReadOnlyCourseRepository implements CourseReader {
    @Override
    public Course getById(String id) {
        System.out.println("Log: Чтение из базы (ReadOnly)");
        return new Course(id, "Базовый Java");
    }
}
