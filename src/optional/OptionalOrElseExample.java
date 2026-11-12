package optional;

import java.util.Optional;

import database.data.Student;
import database.data.StudentDataBase;

public class OptionalOrElseExample {

    private static void optionalOrElse() {
        Optional<Student> studentOptional = Optional.ofNullable(StudentDataBase.studentSupplier.get());
        String name = studentOptional.map(Student::getName).orElse("Default");
        System.out.println(name);
    }

    private static void optionalOrElseGet() {
        Optional<Student> studentOptional = Optional.ofNullable(StudentDataBase.studentSupplier.get());
        String name = studentOptional.map(Student::getName).orElseGet(() -> "Default");
        System.out.println(name);
    }

    private static void optionalOrElseThrow() {
        Optional<Student> studentOptional = Optional.ofNullable(StudentDataBase.studentSupplier.get());
        String name = studentOptional.map(Student::getName).orElseThrow(() -> new RuntimeException("No data available"));
        System.out.println(name);
    }

    public static void main(String[] args) {
        OptionalOrElseExample.optionalOrElse();
        OptionalOrElseExample.optionalOrElseGet();
        OptionalOrElseExample.optionalOrElseThrow();
    }

}
