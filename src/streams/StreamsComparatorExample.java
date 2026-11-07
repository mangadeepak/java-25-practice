package streams;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import database.data.Student;
import database.data.StudentDataBase;

public class StreamsComparatorExample {

    private static void printSortedStudentList(List<Student> students) {
        System.out.println("============== List of sorted students =========");
        List<Student> sortedList = students
                                        .stream()
                                        .sorted(Comparator.comparing(Student::getName))
                                        .collect(Collectors.toList());
        sortedList.forEach(System.out::println);

    }

    public static void main(String[] args) {
        List<Student> students = StudentDataBase.getAllStudents();
        StreamsComparatorExample.printSortedStudentList(students);

    }

}
