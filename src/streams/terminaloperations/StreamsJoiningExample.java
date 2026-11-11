package streams.terminaloperations;

import java.util.stream.Collectors;

import database.data.Student;
import database.data.StudentDataBase;

public class StreamsJoiningExample {

    private static String joining_1() {
        return StudentDataBase.getAllStudents().stream().map(Student::getName).collect(Collectors.joining());
    }

    private static String joining_2() {
        return StudentDataBase.getAllStudents().stream().map(Student::getName).collect(Collectors.joining(" "));
    }

    private static String joining_3() {
        return StudentDataBase.getAllStudents().stream().map(Student::getName).collect(Collectors.joining(" ", "(", ")"));
    }

    public static void main(String[] args) {
        System.out.println("Result from joining_1(): " + StreamsJoiningExample.joining_1());
        System.out.println("Result from joining_2(): " + StreamsJoiningExample.joining_2());
        System.out.println("Result from joining_3(): " + StreamsJoiningExample.joining_3());
    }

}
