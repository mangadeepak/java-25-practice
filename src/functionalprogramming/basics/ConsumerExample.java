package functionalprogramming.basics;

import java.util.List;
import java.util.function.Consumer;

import functionalprogramming.basics.data.Student;
import functionalprogramming.basics.data.StudentDataBase;

public class ConsumerExample {


    static Consumer<Student> c0 = student -> System.out.println(student);
    static Consumer<Student> c1 = student -> System.out.print(student.getName());
    static Consumer<Student> c2 = student -> System.out.println(student.getActivities());

    public static void printStudents() {
        System.out.println("=========Executing printStudents ==========");
        List<Student> students = StudentDataBase.getAllStudents();
        students.forEach(c0);
    }

    public static void printNameAndActivities() {
        System.out.println("=========Executing printNameAndActivities ==========");
        List<Student> students = StudentDataBase.getAllStudents();
        students.forEach(c1.andThen(c2));
    }

    public static void printNameAndActivitiesUsingConditions() {
        System.out.println("=========Executing printNameAndActivitiesUsingConditions ==========");
        List<Student> students = StudentDataBase.getAllStudents();
        students.forEach(student -> {
            if(student.getGradeLevel()>=3 && student.getGpa() >= 3.9) {
                c1.andThen(c2).accept(student);
            }
        });
    }


    public static void main(String[] args) {
        Consumer<String> c1 = (s) -> System.out.println(s.toUpperCase());
        c1.accept("Hello Deepak");

        ConsumerExample.printStudents();
        ConsumerExample.printNameAndActivities();
        ConsumerExample.printNameAndActivitiesUsingConditions();

    }

}
