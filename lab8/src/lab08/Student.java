package lab08;

import java.util.Objects;

public class Student {
    private final String firstName;
    private final String lastName;
    private final String recordBookNumber;
    private final double averageGrade;

    public Student(String firstName, String lastName, String recordBookNumber, double averageGrade) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.recordBookNumber = recordBookNumber;
        this.averageGrade = averageGrade;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getRecordBookNumber() {
        return recordBookNumber;
    }

    public double getAverageGrade() {
        return averageGrade;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Student other)) {
            return false;
        }
        return Objects.equals(recordBookNumber, other.recordBookNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(recordBookNumber);
    }

    @Override
    public String toString() {
        return lastName + " " + firstName + " (залікова: " + recordBookNumber + ", бал: " + averageGrade + ")";
    }
}
