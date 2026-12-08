package lab08;

import java.util.Set;

public class Main {

    public static void main(String[] args) {
        Institute institute = new Institute("КПІ ім. Ігоря Сікорського");

        Faculty f1 = new Faculty("ФІОТ");
        f1.addStudent(new Student("Олена", "Бондар", "ІК-4101", 98.5));
        f1.addStudent(new Student("Олександр", "Коваленко", "ІК-4102", 88.0));
        f1.addStudent(new Student("Марія", "Шевченко", "ІК-4103", 95.0));

        Faculty f2 = new Faculty("ФММ");
        f2.addStudent(new Student("Анна", "Мельник", "КМ-4201", 100.0));
        f2.addStudent(new Student("Іван", "Ткаченко", "КМ-4202", 91.5));

        institute.addFaculty(f1);
        institute.addFaculty(f2);

        System.out.println("Інститут: " + institute.getName());
        System.out.println("1) Загальна кількість студентів: " + institute.getTotalStudentCount());
        System.out.println("2) Найбільший факультет: " + institute.getLargestFaculty());

        System.out.println("3) Студенти із середнім балом 95..100:");
        Set<Student> excellent = institute.getExcellentStudents();
        for (Student student : excellent) {
            System.out.println("   - " + student);
        }

        System.out.println("4) Пошук за заліковою КМ-4201 (HashMap): "
                + institute.findStudentByRecordBook("КМ-4201"));
    }
}
