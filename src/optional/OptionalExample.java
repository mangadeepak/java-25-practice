package optional;

import java.util.Optional;

import database.data.Student;
import database.data.StudentDataBase;

public class OptionalExample {

    private static String getStudentName() {
        System.out.println("================== Executing getStudentName() ===============");
        Student student = StudentDataBase.studentSupplier.get();
        if(null != student) {
            return student.getName();
        }
        return null;
    }

    private static Optional<String> getStudentNameOptional() {
        System.out.println("================== Executing getStudentNameOptional() ===============");
        Optional<Student> student = Optional.ofNullable(StudentDataBase.studentSupplier.get());
        if(student.isPresent()) {
            return student.map(Student::getName);
        }
        return Optional.empty();
    }

    public static void main(String[] args) {
        System.out.println("Length of student name is : " + OptionalExample.getStudentName().length());
        Optional<String> name = OptionalExample.getStudentNameOptional();
        if(name.isPresent()) {
            System.out.println("Length of student name is : " + name.get().length());
        } else {
            System.out.println("Name not found.");
        }
    }

}
