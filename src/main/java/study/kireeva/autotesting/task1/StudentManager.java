package study.kireeva.autotesting.task1;

import java.util.Set;

public class StudentManager {

    public static Double averageGrade(Student student) {
        return student.getGrades().stream()
                .mapToDouble(Double::doubleValue)
                .average()
                .orElse(0.0);
    }

    public static void removeStudents(Set<Student> students) {
        students.removeIf(student -> averageGrade(student) < 3.0);
    }

    public static void promoteStudents(Set<Student> students) {
        for (Student student : students) {
            if (averageGrade(student) >= 3.0) {
                student.setCourse(student.getCourse() + 1);
            }
        }
    }

    public static void printStudents(Set<Student> students, int course) {
        System.out.println("Студенты " + course + " курса:");
        students.stream()
                .filter(s -> s.getCourse() == course)
                .map(Student::getName)
                .forEach(System.out::println);
    }
}
