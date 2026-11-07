package functionalprogramming.basics;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.Predicate;

import functionalprogramming.basics.data.Student;
import functionalprogramming.basics.data.StudentDataBase;

public class BiFunctionalExample {

    static BiFunction<List<Student>, Predicate<Student>, Map<String, Double>> b1 = (students, studentPredicate) -> {
        Map<String, Double> studentNameAndGpa = new HashMap<>();
        students.forEach(student -> {
            if(studentPredicate.test(student)) {
                studentNameAndGpa.put(student.getName(), student.getGpa());
            }
        });
        return studentNameAndGpa;
    };

    public static void main(String[] args) {
        System.out.println(BiFunctionalExample.b1.apply(StudentDataBase.getAllStudents(), PredicateExample.p2));
    }

}
