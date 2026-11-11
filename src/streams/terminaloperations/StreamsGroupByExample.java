package streams.terminaloperations;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import database.data.Student;
import database.data.StudentDataBase;

public class StreamsGroupByExample {

    private static void groupByExample1(List<Student> students) {
        System.out.println("================== Executing groupByExample1() =================");
        Map<String, List<Student>> map = students
                                            .stream()
                                            .collect(Collectors.groupingBy(Student::getGender));
        for(String key: map.keySet()) {
            System.out.print("Students under "+key+" gender category are as follows :\n");
            System.out.print("-------------------------------------------------------\n");
            System.out.println(map.get(key));
        }
    }

    private static void customizedGroupByExample1(List<Student> students) {
        System.out.println("================== Executing customizedGroupByExample1() =================");
        Map<String, List<Student>> map = students
                                            .stream()
                                            .collect(Collectors.groupingBy((student) -> student.getGpa()>=3.8 ? "Outstanding": "Average"));
        for(String key: map.keySet()) {
            System.out.print("Students under "+key+" category are as follows :\n");
            System.out.print("-------------------------------------------------------\n");
            System.out.println(map.get(key));
        }
    }

    private static void twoLevelGroupingExample1(List<Student> students) {
        System.out.println("================== Executing twoLevelGroupingExample1() =================");
        Map<Integer, Map<String, List<Student>>> map = students
                                            .stream()
                                            .collect(Collectors.groupingBy(Student::getGradeLevel, Collectors.groupingBy((student) -> student.getGpa()>=3.8 ? "Outstanding": "Average")));
        System.out.println(map);
                                                
    }


    private static void twoLevelGroupingExample2(List<Student> students) {
        System.out.println("================== Executing twoLevelGroupingExample2() =================");
        Map<Integer, Integer> map = students
                                        .stream()
                                        .collect(Collectors.groupingBy(Student::getGradeLevel, Collectors.summingInt(Student::getNoteBooks)));
        System.out.println(map);
        
    }

    private static void threeLevelGroupingExample(List<Student> students) {
        System.out.println("================== Executing threeLevelGroupingExample() =================");
        LinkedHashMap<String, Set<Student>> map = students
                                        .stream()
                                        .collect(Collectors.groupingBy(Student::getName, LinkedHashMap::new, Collectors.toSet()));
        System.out.println(map);
        for(String key: map.keySet()) {
            System.out.print("Students with name "+key+" follows :\n");
            System.out.print("-------------------------------------------------------\n");
            System.out.println(map.get(key));
        }
        
    }

    private static void calculateTopGrade(List<Student> students) {
        System.out.println("================== Executing calculateTopGrade() =================");
        Map<Integer, Student> map = students
                                        .stream()
                                        .collect(
                                            Collectors.groupingBy(
                                                Student::getGradeLevel
                                                , Collectors.collectingAndThen(Collectors.maxBy(Comparator.comparing(Student::getGpa)), Optional::get)
                                            )
                                        );
        System.out.println(map);
    }

    private static void calculateLeastGrade(List<Student> students) {
        System.out.println("================== Executing calculateTopGrade() =================");
        Map<Integer, Student> map = students
                                        .stream()
                                        .collect(
                                            Collectors.groupingBy(
                                                Student::getGradeLevel
                                                , Collectors.collectingAndThen(Collectors.minBy(Comparator.comparing(Student::getGpa)), Optional::get)
                                            )
                                        );
        System.out.println(map);
    }

    public static void main(String[] args) {
        List<Student> students = StudentDataBase.getAllStudents();
        StreamsGroupByExample.groupByExample1(students);
        StreamsGroupByExample.customizedGroupByExample1(students);
        StreamsGroupByExample.twoLevelGroupingExample1(students);
        StreamsGroupByExample.twoLevelGroupingExample2(students);
        StreamsGroupByExample.threeLevelGroupingExample(students);
        StreamsGroupByExample.calculateTopGrade(students);
        StreamsGroupByExample.calculateLeastGrade(students);
    }

}
