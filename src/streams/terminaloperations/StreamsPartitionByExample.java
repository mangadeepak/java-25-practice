package streams.terminaloperations;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Collectors;

import database.data.Student;
import database.data.StudentDataBase;

public class StreamsPartitionByExample {

    private static void partitionBy_1(List<Student> students) {
        System.out.println("========= Executing partitionBy_1() ==============");
        Predicate<Student> gpaPredicate = student -> student.getGpa() >= 3.8;
        Map<Boolean, List<Student>> map = students.stream().collect(Collectors.partitioningBy(gpaPredicate));
        System.out.println(map);
    }

    private static void partitionBy_2(List<Student> students) {
        System.out.println("========= Executing partitionBy_2() ==============");
        Predicate<Student> gpaPredicate = student -> student.getGpa() >= 3.8;
        Map<Boolean, Set<Student>> map = students.stream().collect(Collectors.partitioningBy(gpaPredicate, Collectors.toSet()));
        System.out.println(map);
    }

    public static void main(String[] args) {
        List<Student> students = StudentDataBase.getAllStudents();
        StreamsPartitionByExample.partitionBy_1(students);
        StreamsPartitionByExample.partitionBy_2(students);
    }

}
