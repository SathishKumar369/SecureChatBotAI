package util;

import java.util.HashMap;
import java.util.Map;

public class UserAuth {
    private Map<String, String> users;

    public UserAuth() {
        users = new HashMap<>();
        // Example users — replace with DB or secure storage
        users.put("admin", "password123");
        users.put("user", "pass");
    }

    public boolean authenticate(String username, String password) {
        return users.containsKey(username) && users.get(username).equals(password);
    }
}
