public abstract class BaseEntity implements Identifiable<String> {
    private String id;
    
    public BaseEntity(String id) {
        this.id = id;
    }
    
    @Override
    public String getId() {
        return id;
    }
}
