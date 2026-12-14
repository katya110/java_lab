import java.util.List;

public interface Repository<T extends Identifiable<ID>, ID> {
    void save(T entity);
    T findById(ID id);
    List<T> findAll();
    void deleteById(ID id);
}
