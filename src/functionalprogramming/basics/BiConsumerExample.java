package functionalprogramming.basics;

import java.util.List;
import java.util.function.BiConsumer;

import functionalprogramming.basics.data.Student;
import functionalprogramming.basics.data.StudentDataBase;

public class BiConsumerExample {

    public static void printNameAndActivities() {
        System.out.println("\n=========Executing printNameAndActivities() =================");
        List<Student> students = StudentDataBase.getAllStudents();
        BiConsumer<String, List<String>> biConsumer = (name, activities) -> System.out.println(name +"  :  "+activities);
        students.forEach(student -> biConsumer.accept(student.getName(), student.getActivities()));
    }

    public static void main(String[] args) {
        BiConsumer<String, String> biConsumer = (a,b) -> {System.out.printf("%s %s, Welcome to Java World",a,b);};
        biConsumer.accept("Hello", "Deepak");

        BiConsumer<Integer, Integer> multiply = (a,b) -> {System.out.printf("\nMultiptiplication : (%d * %d) = %d", a,b, a*b);};
        BiConsumer<Integer, Integer> division = (a,b) -> {System.out.printf("\nDivision : (%d / %d) = %d", a,b, a/b);};
        multiply.andThen(division).accept(10, 5);

        BiConsumerExample.printNameAndActivities();
    }

}
