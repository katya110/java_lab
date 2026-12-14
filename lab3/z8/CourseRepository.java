public interface CourseRepository extends CourseReader {
    void save(Course course);
}
