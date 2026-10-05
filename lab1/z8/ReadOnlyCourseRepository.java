public class ReadOnlyCourseRepository implements ReadableRepository<Course> {
    private final java.util.List<Course> data;

    public ReadOnlyCourseRepository(java.util.List<Course> data) {
        this.data = new java.util.ArrayList<>(data);
    }

    @Override
    public Course find(String id) {
        for (Course c : data) {
            if (c.getId().equals(id)) return c;
        }
        return null;
    }

    @Override
    public java.util.List<Course> findAll() { return new java.util.ArrayList<>(data); }
}