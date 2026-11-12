package defaults;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;

import database.data.Student;
import database.data.StudentDataBase;

public class DefaultMethodsExample2 {

    static Consumer<Student> studentConsumer = (student) -> System.out.println(student);
    static Comparator<Student> nameComparator = Comparator.comparing(Student::getName);
    static Comparator<Student> gpaComparator = Comparator.comparingDouble(Student::getGpa);
    static Comparator<Student> gradeComparator = Comparator.comparingDouble(Student::getGradeLevel);

    private static void sortByName(List<Student> students) {
        System.out.println("=========== After Sort =============");
        students.sort(nameComparator);
        students.forEach(studentConsumer);
    }

    private static void sortByGPA(List<Student> students) {
        System.out.println("=========== Sort by GPA =============");
        students.sort(gpaComparator);
        students.forEach(studentConsumer);
    }


    private static void comparatorChain(List<Student> students) {
        System.out.println("=========== Comparator chain =============");
        students.sort(gradeComparator.thenComparing(nameComparator));
        students.forEach(studentConsumer);
    }

    private static void sortWithNullValues(List<Student> students) {
        System.out.println("=========== Sort With Null Values =============");
        students.add(null);
        students.sort(Comparator.nullsFirst(nameComparator));
        students.forEach(studentConsumer);
    }

    public static void main(String[] args) {
        List<Student> students = StudentDataBase.getAllStudents();
        System.out.println(students);
        System.out.println("=========== Before Sort =============");
        students.forEach(studentConsumer);
        
        DefaultMethodsExample2.sortByName(students);
        DefaultMethodsExample2.sortByGPA(students);
        DefaultMethodsExample2.comparatorChain(students);
        DefaultMethodsExample2.sortWithNullValues(new ArrayList<Student>(students));
        
    }

}
