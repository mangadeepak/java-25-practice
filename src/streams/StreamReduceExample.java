package streams;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import database.data.Student;
import database.data.StudentDataBase;

public class StreamReduceExample {

    private static void performMultiplication(List<Integer> numbers) {
        System.out.println("======== Executing performMultiplication()=========");
        Optional<Integer> result = numbers
                        .stream()
                        .reduce((num1, num2) -> num1*num2);
        System.out.println("Multiplication result is : "+result.get());
        System.out.println("Multiplication result is : "+result.orElse(0));
    }

    private static void printStudentWithHighestGPA(List<Student> students) {
        Optional<String> studentNameWithHigeshtGPA = students
                                        .stream()
                                        .reduce((student1, student2) -> {
                                            if(student1.getGpa() > student2.getGpa()) {
                                                return student1;
                                            } else {
                                                return student2;
                                            }
                                        })
                                        .map(student -> student.getName());
        System.out.println("Student with hightest GPA is : " + studentNameWithHigeshtGPA.get());
    }

    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1,3,5,7);
        StreamReduceExample.performMultiplication(numbers);
        StreamReduceExample.printStudentWithHighestGPA(StudentDataBase.getAllStudents());
    }

}
