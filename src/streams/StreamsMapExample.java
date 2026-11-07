package streams;

import java.util.List;
import java.util.stream.Collectors;

import database.data.Student;
import database.data.StudentDataBase;

public class StreamsMapExample {

    private static List<String> namesList(List<Student> students) {
        List<String> studentName = students.stream().map(Student::getName).collect(Collectors.toList());
        return studentName;
    }

    private static List<String> namesListWithUpperCase(List<Student> students) {
        List<String> studentName = students.stream().map(Student::getName).map(String::toUpperCase).collect(Collectors.toList());
        return studentName;
    }

    public static void main(String[] args) {
        List<Student> students = StudentDataBase.getAllStudents();
        System.out.println(StreamsMapExample.namesList(students));
        System.out.println(StreamsMapExample.namesListWithUpperCase(students));
    }

}
