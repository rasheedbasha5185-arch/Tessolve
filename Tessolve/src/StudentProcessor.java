import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

class Student {
    private String name;
    private String role;
    private LocalDateTime lastLog;

    public Student(String name, String role, LocalDateTime lastLog) {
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
        return "Student{" +
                "name='" + name + '\'' +
                ", role='" + role + '\'' +
                ", lastLog=" + lastLog +
                '}';
    }
}

public class StudentProcessor {
    public static void main(String[] args) {
        List<Student> students = Arrays.asList(
                new Student("Rasheed", "Admin", LocalDateTime.of(2025, 9, 5, 10, 30)),
                new Student("Maneesha", "User", LocalDateTime.of(2025, 9, 7, 9, 45)),
                new Student("Raghu", "User", LocalDateTime.of(2025, 9, 7, 10, 10)),
                new Student("Ankit", "Manager", LocalDateTime.of(2025, 9, 8, 12, 15))
        );

        // ✅ 1. Sort by lastLog in descending order
        List<Student> sortedByLastLog = students.stream()
                .sorted(Comparator.comparing(Student::getLastLog).reversed())
                .collect(Collectors.toList());

        System.out.println("Sorted Students by lastLog (desc):");
        sortedByLastLog.forEach(System.out::println);

        // ✅ 2. Map<Role, List<Name>>
        Map<String, List<String>> roleToNames = students.stream()
                .collect(Collectors.groupingBy(
                        Student::getRole,                           // Key → role
                        Collectors.mapping(Student::getName, Collectors.toList()) // Value → list of names
                ));

        System.out.println("\nRole to Names Mapping:");
        roleToNames.forEach((role, names) ->
                System.out.println(role + " -> " + names));
    }
}
