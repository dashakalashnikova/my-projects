package lab07;

import java.util.ArrayList;
import java.util.List;

public class Faculty {
    private String name;
    private List<Student> students = new ArrayList<>();

    public Faculty(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    @Override
    public String toString() {
        return name + " (студентів: " + students.size() + ")";
    }
}
