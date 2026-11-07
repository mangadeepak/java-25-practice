package functionalprogramming.basics;

import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.BiPredicate;
import java.util.function.Consumer;
import java.util.function.Predicate;

import functionalprogramming.basics.data.Student;
import functionalprogramming.basics.data.StudentDataBase;

public class PredicateAndConsumerExample {

    Predicate<Student> p1 = student -> student.getGradeLevel() >= 3;
    Predicate<Student> p2 = student -> student.getGpa() >= 3.9;
    BiConsumer<String, List<String>> biConsumer = (name, activities) -> {
        System.out.println("Student "+name+" involved in activities :"+activities);
    };
    BiPredicate<Integer, Double> biPredicate = (gradeLevel, gpa) -> gradeLevel >=3 && gpa >=3.9;
    Consumer<Student> studentConsumer = student -> {
        if(p1.and(p2).test(student)) {
            biConsumer.accept(student.getName(), student.getActivities());
        }
    };

    Consumer<Student> studentConsumer1 = student -> {
        if(biPredicate.test(student.getGradeLevel(), student.getGpa())) {
            biConsumer.accept(student.getName(), student.getActivities());
        }
    };
    

    public void printNameAndActivities(List<Student> students) {
        System.out.println("============Executing printNameAndActivities()==============");
        students.forEach(studentConsumer);
    }

    public void printNameAndActivitiesUsingBiPredicate(List<Student> students) {
        System.out.println("============Executing printNameAndActivitiesUsingBiPredicate()==============");
        students.forEach(studentConsumer1);
    }

    public static void main(String[] args) {
        List<Student> students = StudentDataBase.getAllStudents();
        new PredicateAndConsumerExample().printNameAndActivities(students);
        new PredicateAndConsumerExample().printNameAndActivitiesUsingBiPredicate(students);
    }
}
