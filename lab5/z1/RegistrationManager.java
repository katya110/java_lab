import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class RegistrationManager {
    private final List<String> registrations = new ArrayList<>();

    public void register(String user) {
        registrations.add(user);
    }

    public void insert(int index, String user) {
        registrations.add(index, user);
    }

    public void remove(String user) {
        registrations.remove(user);
    }

    public List<String> findDuplicates() {
        Set<String> seen = new HashSet<>();
        Set<String> duplicates = new HashSet<>();
        for (String user : registrations) {
            if (!seen.add(user)) {
                duplicates.add(user);
            }
        }
        return new ArrayList<>(duplicates);
    }

    public List<String> getRegistrations() {
        return new ArrayList<>(registrations);
    }
}
