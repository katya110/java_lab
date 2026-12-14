public interface DbConnection extends AutoCloseable {
    Course findCourse(String courseId) throws DataAccessException;
    void saveCourse(Course course) throws DataAccessException;
    
    @Override
    void close() throws DataAccessException;
}
