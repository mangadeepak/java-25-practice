package functionalprogramming.basics;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import functionalprogramming.basics.data.Student;
import functionalprogramming.basics.data.StudentDataBase;

public class FunctionExample {

    static Function<String, String> function0 = name -> name.toUpperCase();
    static Function<String, String> function1 = name -> name.toUpperCase().concat("World");
    static Function<List<Student>, Map<String, Double>> studentFunction = (students -> {
        Map<String, Double> studentGradeMap = new HashMap<>();
        students.forEach(student -> {
            if(PredicateExample.p2.and(PredicateExample.p3).test(student))
                studentGradeMap.put(student.getName(), student.getGpa());
        });
        return studentGradeMap;
    });

    private static String performConcat(String str) {
        return FunctionExample.function1.apply(str);
    }

    public static void main(String[] args) {
        System.out.println(function0.apply("hello "));
        //compse will execute funtion0 first and then function0
        System.out.println(function0.andThen(function1).apply("hello "));
        //compse will execute funtion1 first and then function0
        System.out.println(function0.compose(function1).apply("hello "));
        System.out.println(performConcat("hello"));
        System.out.println(studentFunction.apply(StudentDataBase.getAllStudents()));
    } 
}
