package streams;

import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

import database.data.Student;
import database.data.StudentDataBase;

public class StreamsExample {

    public static void main(String[] args) {

        Predicate<Student> gradePredicate = student -> student.getGradeLevel()>=3;
        Predicate<Student> gpaPredicate = student -> student.getGpa()>=3.9;

        List<Student> students = StudentDataBase.getAllStudents();
        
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

        System.out.println("=============== Students with Grade level >=3 and gpa >3.9 with parallel streams ================");
        System.out.println(students
            .parallelStream()
            .filter(gradePredicate)
            .filter(gpaPredicate)
            .collect(Collectors.toMap(Student::getName, Student::getActivities)));
    }

}
