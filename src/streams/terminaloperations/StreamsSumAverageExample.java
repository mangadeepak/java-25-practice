package streams.terminaloperations;

import java.util.stream.Collectors;

import database.data.Student;
import database.data.StudentDataBase;

public class StreamsSumAverageExample {

    private static void sumIntExample() {
        System.out.println("============ Executing sumIntExample() =================");
        System.out.println(StudentDataBase
            .getAllStudents()
            .stream()
            .collect(Collectors.summingInt(Student::getNoteBooks)));
    }

    private static void averageIntExample() {
        System.out.println("============ Executing averageIntExample() =================");
        System.out.println(StudentDataBase
            .getAllStudents()
            .stream()
            .collect(Collectors.averagingInt(Student::getNoteBooks)));
    }
    
    public static void main(String[] args) {
        StreamsSumAverageExample.sumIntExample();
        StreamsSumAverageExample.averageIntExample();
    }

}
