public abstract class BaseEntity implements Identifiable {
    private final String id;

    protected BaseEntity(String id) {
        this.id = id;
    }

    @Override
    public String getId() {
        return id;
    }
}
