public interface ReadableRepository<T> {
    T find(String id);
    java.util.List<T> findAll();
}