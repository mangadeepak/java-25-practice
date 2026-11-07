package functionalprogramming.basics;

import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;

import functionalprogramming.basics.data.Student;
import functionalprogramming.basics.data.StudentDataBase;

public class SupplierExample {

    public static void main(String[] args) {
        Supplier<Student> studentSupplier = () ->{
            return new Student("Deepak", 4, 3.9, "male",Arrays.asList("swimming", "basketball","volleyball"));
        };
        Supplier<List<Student>> listSupplier = () ->{
            return StudentDataBase.getAllStudents();
        };
        System.out.println(studentSupplier.get());
        System.out.println(listSupplier.get());
    }

}
