public class InMemoryCourseRepository implements WritableRepository<Course> {
    private final java.util.Map<String, Course> data = new java.util.HashMap<>();

    @Override
    public Course find(String id) { return data.get(id); }

    @Override
    public java.util.List<Course> findAll() { return new java.util.ArrayList<>(data.values()); }

    @Override
    public void save(Course course) { 
        data.put(course.getId(), course);
        System.out.println("сохранено: " + course.getTitle());
    }

    @Override
    public void delete(String id) { 
        data.remove(id);
        System.out.println("удалено: " + id);
    }
}