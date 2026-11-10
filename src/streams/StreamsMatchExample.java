package streams;

import java.util.List;

import database.data.Student;
import database.data.StudentDataBase;

public class StreamsMatchExample {

    private static void testAllMatch(List<Student> students) {
        System.out.println("=============== Executing testAllMatch() ================");
        System.out.println("Does all students have GPA >=3.5 ? " + students.stream().allMatch(student -> student.getGpa()>=3.5));
        System.out.println("Does all students have GPA >=3.9 ? " + students.stream().allMatch(student -> student.getGpa()>=3.9));
    }


    private static void testAnyMatch(List<Student> students) {
        System.out.println("=============== Executing testAnyMatch() ================");
        System.out.println("Does any student have GPA >=4.0 ? " + students.stream().anyMatch(student -> student.getGpa()>=4.0));
    }


    private static void testNoneMatch(List<Student> students) {
        System.out.println("=============== Executing testNoneMatch() ================");
        System.out.println("Does any student have GPA >=4.1 ? " + students.stream().noneMatch(student -> student.getGpa()>=4.1));
    }


    public static void main(String[] args) {
        List<Student> students = StudentDataBase.getAllStudents();
        StreamsMatchExample.testAllMatch(students);
        StreamsMatchExample.testAnyMatch(students);
        StreamsMatchExample.testNoneMatch(students);
    }

}
