package lab08;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class Institute {
    private final String name;
    private final Set<Faculty> faculties = new HashSet<>();

    public Institute(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public Set<Faculty> getFaculties() {
        return faculties;
    }

    public boolean addFaculty(Faculty faculty) {
        return faculties.add(faculty);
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
    public Set<Student> getExcellentStudents() {
        Set<Student> result = new HashSet<>();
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

    // Додаткова функціональність (HashMap): пошук студента за номером залікової книжки
    public Student findStudentByRecordBook(String recordBookNumber) {
        Map<String, Student> studentMap = new HashMap<>();
        for (Faculty faculty : faculties) {
            for (Student student : faculty.getStudents()) {
                studentMap.put(student.getRecordBookNumber(), student);
            }
        }
        return studentMap.get(recordBookNumber);
    }
}
