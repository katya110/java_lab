public class DataEntity {
    private final String name;

    public DataEntity(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "DataEntity{name='" + name + "', hash=" + System.identityHashCode(this) + "}";
    }
}
