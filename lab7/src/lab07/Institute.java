package lab07;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Institute {
    private String name;
    private List<Faculty> faculties = new ArrayList<>();

    public Institute(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public List<Faculty> getFaculties() {
        return faculties;
    }

    public void addFaculty(Faculty faculty) {
        faculties.add(faculty);
    }

    // Задача 1: загальна кількість студентів (тип c — типізований цикл for-each)
    public int getTotalStudentCount() {
        int count = 0;
        for (Faculty faculty : faculties) {
            for (Student student : faculty.getStudents()) {
                count++;
            }
        }
        return count;
    }

    // Задача 2: факультет з найбільшою кількістю студентів (тип b — типізований ітератор)
    public Faculty getLargestFaculty() {
        Iterator<Faculty> it = faculties.iterator();
        if (!it.hasNext()) {
            return null;
        }

        Faculty largest = it.next();
        while (it.hasNext()) {
            Faculty current = it.next();
            if (current.getStudents().size() > largest.getStudents().size()) {
                largest = current;
            }
        }
        return largest;
    }

    // Задача 3: студенти із середнім балом 95..100 (тип a — нетипізований ітератор)
    @SuppressWarnings("rawtypes")
    public List<Student> getExcellentStudents() {
        List<Student> result = new ArrayList<>();
        Iterator facultyIt = faculties.iterator();

        while (facultyIt.hasNext()) {
            Faculty faculty = (Faculty) facultyIt.next();
            Iterator studentIt = faculty.getStudents().iterator();

            while (studentIt.hasNext()) {
                Student student = (Student) studentIt.next();
                if (student.getAverageGrade() >= 95 && student.getAverageGrade() <= 100) {
                    result.add(student);
                }
            }
        }
        return result;
    }
}
