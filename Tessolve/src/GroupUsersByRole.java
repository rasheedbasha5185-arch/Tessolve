import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

class User {
    private String name;
    private String role;
    private LocalDateTime lastLog;

    public User(String name, String role, LocalDateTime lastLog) {
        this.name = name;
        this.role = role;
        this.lastLog = lastLog;
    }

    public String getName() {
        return name;
    }

    public String getRole() {
        return role;
    }

    public LocalDateTime getLastLog() {
        return lastLog;
    }

    @Override
    public String toString() {
        return name + " (lastLog=" + lastLog + ")";
    }
}

public class GroupUsersByRole {
    public static void main(String[] args) {
        List<User> users = List.of(
                new User("Alice", "ADMIN", LocalDateTime.parse("2023-09-10T12:00:00")),
                new User("Bob", "USER", LocalDateTime.parse("2023-09-12T08:30:00")),
                new User("Carol", "ADMIN", LocalDateTime.parse("2023-09-11T09:15:00")),
                new User("David", "USER", LocalDateTime.parse("2023-09-10T10:00:00"))
        );

        // ✅ Group by role
        Map<String, List<User>> usersByRole = users.stream()
                .collect(Collectors.groupingBy(User::getRole));

        // ✅ Print role -> list of users
        usersByRole.forEach((role, userList) -> {
            System.out.println(role + " -> " + userList);
        });
    }
}
