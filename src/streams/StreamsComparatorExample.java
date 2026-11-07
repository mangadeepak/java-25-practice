package streams;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import database.data.Student;
import database.data.StudentDataBase;

public class StreamsComparatorExample {

    private static void sortStudentsByName(List<Student> students) {
        System.out.println("============== Sorted students, by name =========");
        List<Student> sortedList = students
                                        .stream()
                                        .sorted(Comparator.comparing(Student::getName))
                                        .collect(Collectors.toList());
        sortedList.forEach(System.out::println);

    }

    private static void sortStudentsByGpa(List<Student> students) {
        System.out.println("============== Sorted students, by GPA in Asc order =========");
        List<Student> sortedList = students
                                        .stream()
                                        .sorted(Comparator.comparing(Student::getGpa))
                                        .collect(Collectors.toList());
        sortedList.forEach(System.out::println);

    }

    private static void sortStudentsByGpaInDescOrder(List<Student> students) {
        System.out.println("============== Sorted students, by GPA in Desc order =========");
        List<Student> sortedList = students
                                        .stream()
                                        .sorted(Comparator.comparing(Student::getGpa).reversed())
                                        .collect(Collectors.toList());
        sortedList.forEach(System.out::println);

    }

    public static void main(String[] args) {
        List<Student> students = StudentDataBase.getAllStudents();
        StreamsComparatorExample.sortStudentsByName(students);
        StreamsComparatorExample.sortStudentsByGpa(students);
        StreamsComparatorExample.sortStudentsByGpaInDescOrder(students);
    }

}
