import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class SessionRegistry {
    private final ConcurrentHashMap<String, SessionInfo> activeSessions = new ConcurrentHashMap<>();

    public boolean createIfAbsent(String userId, AtomicInteger createdCounter) {
        AtomicInteger localFlag = new AtomicInteger(0);
        activeSessions.computeIfAbsent(userId, id -> {
            localFlag.set(1);
            createdCounter.incrementAndGet();
            return new SessionInfo(id);
        });
        return localFlag.get() == 1;
    }

    public Optional<SessionInfo> get(String userId) {
        return Optional.ofNullable(activeSessions.get(userId));
    }

    public boolean remove(String userId, String sessionId) {
        SessionInfo current = activeSessions.get(userId);
        if (current == null) {
            return false;
        }
        return activeSessions.remove(userId, current) && current.getSessionId().equals(sessionId);
    }

    public int size() {
        return activeSessions.size();
    }

    public Map<String, SessionInfo> snapshot() {
        return Map.copyOf(activeSessions);
    }
}
