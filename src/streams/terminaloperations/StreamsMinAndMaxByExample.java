package streams.terminaloperations;

import java.util.Comparator;
import java.util.stream.Collectors;

import database.data.Student;
import database.data.StudentDataBase;

public class StreamsMinAndMaxByExample {

    private static void minByExample() {
        System.out.println("============ Executing minByExample() =================");
        System.out.println(StudentDataBase
            .getAllStudents()
            .stream()
            .collect(Collectors.minBy(Comparator.comparing(Student::getGpa)))
            .get());
    }

    private static void maxByExample() {
        System.out.println("============ Executing maxByExample() =================");
        System.out.println(StudentDataBase
            .getAllStudents()
            .stream()
            .collect(Collectors.maxBy(Comparator.comparing(Student::getGpa)))
            .get());
    }
    public static void main(String[] args) {
        StreamsMinAndMaxByExample.minByExample();
        StreamsMinAndMaxByExample.maxByExample();
    }

}
