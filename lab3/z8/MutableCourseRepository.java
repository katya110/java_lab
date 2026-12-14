public class MutableCourseRepository implements CourseRepository {
    @Override
    public Course getById(String id) {
        System.out.println("Log: Чтение из базы (Mutable)");
        return new Course(id, "Базовый Java");
    }

    @Override
    public void save(Course course) {
        System.out.println("Log: Сохранение данных курса [" + course.name() + "]");
    }
}
