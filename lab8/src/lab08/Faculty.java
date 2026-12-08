package lab08;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class Faculty {
    private final String name;
    private final Set<Student> students = new HashSet<>();

    public Faculty(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public Set<Student> getStudents() {
        return students;
    }

    public boolean addStudent(Student student) {
        return students.add(student);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Faculty other)) {
            return false;
        }
        return Objects.equals(name, other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public String toString() {
        return name + " (студентів: " + students.size() + ")";
    }
}
