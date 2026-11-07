package functionalprogramming.basics;

import java.util.List;
import java.util.function.Predicate;

import functionalprogramming.basics.data.Student;
import functionalprogramming.basics.data.StudentDataBase;

public class PredicateExample {

    static Predicate<Integer> p0 = (num) -> num % 2 == 0;
    static Predicate<Integer> p1 = (num) -> num % 5 == 0;
    static Predicate<Student> p2 = (student) -> student.getGradeLevel()>=3;
    static Predicate<Student> p3 = (student) -> student.getGpa()>=3.9;

    public static void predicateAnd(int num) {
        System.out.println("=========Executing predicateAnd()==========");
        System.out.println("Is number "+ num + " divisible by 2 and 5 ? " + p0.and(p1).test(num));
    }

    public static void predicateOr(int num) {
        System.out.println("=========Executing predicateOr()==========");
        System.out.println("Is number "+ num + " divisible by 2 or 5 ? " + p0.or(p1).test(num));
    }

    public static void predicateNegate(int num) {
        System.out.println("=========Executing predicateNegate()==========");
        System.out.println("Is number "+ num + " divisible by 2 or 5 ? " + p0.or(p1).negate().test(num));
    }

    public static void filterStudentsWithGradeLevel() {
        System.out.println("=========Executing filterStudentsWithGradeLevel()==========");
        List<Student> students = StudentDataBase.getAllStudents(); 
        students.forEach(student -> {
            if(p2.test(student)) {
                System.out.println(student);
            }
        });
    }

    public static void filterStudentsWithGradeLevelAndGPA() {
        System.out.println("=========Executing filterStudentsWithGradeLevelAndGPA()==========");
        List<Student> students = StudentDataBase.getAllStudents(); 
        students.forEach(student -> {
            if(p2.and(p3).test(student)) {
                System.out.println(student);
            }
        });
    }

    public static void main(String[] args) {
        int number = 5;
        System.out.println("Is Number : "+number+ " an even number ? : "+p0.test(number));
        PredicateExample.predicateAnd(10);
        PredicateExample.predicateAnd(9);
        PredicateExample.predicateOr(15);
        PredicateExample.predicateNegate(15);
        PredicateExample.filterStudentsWithGradeLevel();
        PredicateExample.filterStudentsWithGradeLevelAndGPA();
    }

}
