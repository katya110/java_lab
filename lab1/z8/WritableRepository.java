public interface WritableRepository<T> extends ReadableRepository<T> {
    void save(T entity);
    void delete(String id);
}