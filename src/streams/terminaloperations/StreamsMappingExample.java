package streams.terminaloperations;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import database.data.Student;
import database.data.StudentDataBase;

public class StreamsMappingExample {

    public static void main(String[] args) {
        List<String> namesList = StudentDataBase.getAllStudents().stream().collect(Collectors.mapping(Student::getName, Collectors.toList()));
        System.out.println("Names of students are as follows: " + namesList);

        Set<String> namesSet = StudentDataBase.getAllStudents().stream().collect(Collectors.mapping(Student::getName, Collectors.toSet()));
        System.out.println("Names of students are as follows: " + namesSet);
    } 

}
