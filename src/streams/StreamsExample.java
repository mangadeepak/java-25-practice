package streams;

import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

import database.data.Student;
import database.data.StudentDataBase;

public class StreamsExample {

    static Predicate<Student> gradePredicate = student -> student.getGradeLevel()>=3;
    static Predicate<Student> gpaPredicate = student -> student.getGpa()>=3.9;

    private static void streamBasicExample(List<Student> students) {
        System.out.println("=============== Students and their activities================");
        System.out.println(students
            .stream()
            .collect(Collectors.toMap(Student::getName, Student::getActivities)));
        
        System.out.println("=============== Students with Grade level >=3 ================");
        System.out.println(students
            .stream()
            .filter(gradePredicate)
            .collect(Collectors.toMap(Student::getName, Student::getActivities)));
        
        System.out.println("=============== Students with Grade level >=3 and gpa >3.9 ================");
        System.out.println(students
            .stream()
            .filter(gradePredicate)
            .filter(gpaPredicate)
            .collect(Collectors.toMap(Student::getName, Student::getActivities)));
    }

    private static void parallelStreamBasicExample(List<Student> students) {
        System.out.println("=============== Students with Grade level >=3 and gpa >3.9 with parallel streams ================");
        System.out.println(students
            .parallelStream()
            .filter(gradePredicate)
            .filter(gpaPredicate)
            .collect(Collectors.toMap(Student::getName, Student::getActivities)));
    }

    private static void debugStreamBasicExample(List<Student> students) {
        System.out.println("=============== Debug Streams ======================");  
        students
            .stream()
            .filter(gradePredicate)
            .peek((student) -> System.out.println("After 1st filter : " + student))
            .filter(gpaPredicate)
            .peek((student) -> System.out.println("After 2nd filter : " + student))
            .collect(Collectors.toMap(Student::getName, Student::getActivities)); 
    }

    public static void main(String[] args) {
        List<Student> students = StudentDataBase.getAllStudents();
        StreamsExample.streamBasicExample(students);
        StreamsExample.parallelStreamBasicExample(students);
        StreamsExample.debugStreamBasicExample(students);
    }

}
