import java.time.Instant;
import java.util.UUID;

public class SessionInfo {
    private final String sessionId;
    private final String userId;
    private final Instant createdAt;

    public SessionInfo(String userId) {
        this.sessionId = UUID.randomUUID().toString();
        this.userId = userId;
        this.createdAt = Instant.now();
    }

    public String getSessionId() {
        return sessionId;
    }

    public String getUserId() {
        return userId;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    @Override
    public String toString() {
        return "сессия=" + sessionId.substring(0, 8) + ", пользователь=" + userId;
    }
}
