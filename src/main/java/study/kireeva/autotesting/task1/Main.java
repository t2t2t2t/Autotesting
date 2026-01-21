package study.kireeva.autotesting.task1;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Set<Student> students = new HashSet<>();
        students.add(new Student("Иван", "Группа-1", 2, Arrays.asList(4.5, 3.0, 2.5)));
        students.add(new Student("Мария", "Группа-2", 2, Arrays.asList(2.0, 2.5, 2.0)));
        students.add(new Student("Анна", "Группа-1", 3, Arrays.asList(4.0, 4.5, 5.0)));

        System.out.println("До обработки:");
        students.forEach(System.out::println);

        StudentManager.promoteStudents(students);
        StudentManager.removeStudents(students);

         System.out.println("═".repeat(30));

        System.out.println("После удаления и перевода:");
        students.forEach(System.out::println);

        System.out.println();
        StudentManager.printStudents(students, 3);
    }
}