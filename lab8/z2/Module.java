import java.util.List;

public class Module {
    private final List<String> topics;

    public Module(List<String> topics) {
        this.topics = topics;
    }

    public List<String> getTopics() {
        return topics;
    }
}
