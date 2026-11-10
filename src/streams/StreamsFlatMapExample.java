package streams;

import java.util.List;
import java.util.stream.Collectors;

import database.data.Student;
import database.data.StudentDataBase;

public class StreamsFlatMapExample {

    private static void printStudentActivities(List<Student> students) {
        List<String> activities = students
                                    .stream()
                                    .map(Student::getActivities)//stateless
                                    .flatMap(List::stream)//stateless
                                    .collect(Collectors.toList());
        System.out.println(activities);
    }

    public static void main(String[] args) {
        List<Student> students = StudentDataBase.getAllStudents();
        StreamsFlatMapExample.printStudentActivities(students);
    }

}
