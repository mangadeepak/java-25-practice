package streams;

import java.util.List;

import database.data.Student;
import database.data.StudentDataBase;

public class StreamFindFirstAndFindAnyExample {

    private static void testFindAnyMatch(List<Student> students) {
        System.out.println(students.stream().filter((student) -> student.getGpa()>=3.9).findAny().get());
    }

    private static void testFindFirstMatch(List<Student> students) {
        System.out.println(students.stream().filter((student) -> student.getGpa()>=3.9).findFirst().get());
    }

    public static void main(String[] args) {
      List<Student> students = StudentDataBase.getAllStudents();
        StreamFindFirstAndFindAnyExample.testFindAnyMatch(students);
        StreamFindFirstAndFindAnyExample.testFindFirstMatch(students);
    }

}
