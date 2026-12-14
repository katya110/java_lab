public class ApplicationRequest {
    private final int id;
    private final String payload;

    public ApplicationRequest(int id, String payload) {
        this.id = id;
        this.payload = payload;
    }

    public int getId() {
        return id;
    }

    public String getPayload() {
        return payload;
    }

    @Override
    public String toString() {
        return "заявка#" + id + " (" + payload + ")";
    }
}
