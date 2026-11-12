package optional;

import java.util.Optional;

import database.data.Student;
import database.data.StudentDataBase;

public class OptionalMapFlatMapExampe {

    private static void optionalFilter() {
        System.out.println("============= Executing optionalFilter() ================");
        Optional<Student> opStudent = Optional.ofNullable(StudentDataBase.studentSupplier.get());
        opStudent.filter(student -> student.getGpa()>3.5).ifPresent(student -> System.out.println(student));
    }

    private static void optionalMap() {
        System.out.println("============= Executing optionalMap() ================");
        Optional<Student> opStudent = Optional.ofNullable(StudentDataBase.studentSupplier.get());
        if(opStudent.isPresent()) {
            System.out.println(opStudent.filter(student -> student.getGpa()>3.5).map(Student::getName).get());
        }
    }

    private static void optionalFlatMap() {
        System.out.println("============= Executing optionalFlatMap() ================");
        Optional<Student> opStudent = Optional.ofNullable(StudentDataBase.studentSupplier.get());
        if(opStudent.isPresent()) {
            System.out.println(opStudent
                                .filter(student -> student.getGpa()>=3.5)
                                .flatMap(Student::getBike)
                                .get());
        }
    }

    public static void main(String[] args) {
        OptionalMapFlatMapExampe.optionalFilter();
        OptionalMapFlatMapExampe.optionalMap();
        OptionalMapFlatMapExampe.optionalFlatMap();
    }

}
