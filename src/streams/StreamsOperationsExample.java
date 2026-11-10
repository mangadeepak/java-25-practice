package streams;

import java.util.List;
import java.util.stream.Collectors;

import database.data.Student;
import database.data.StudentDataBase;

public class StreamsOperationsExample {

     private static void printDistinctActivitiesInSortedOrder(List<Student> students) {
        System.out.println("===========Executing printDistinctActivitiesInSortedOrder()");
        List<String> activities = students
                                    .stream()
                                    .map(Student::getActivities)//stateless - as map doesn't need to know other elements to perform its task.
                                    .flatMap(List::stream)//stateless 
                                    .distinct()//stateful - as distinct should have information of other elements in the stream to perform its task.
                                    .sorted()//stateful
                                    .map(String::toUpperCase)//stateless
                                    .collect(Collectors.toList());
        System.out.println(activities);
    }

    private static void printCountOfDistinctActivities(List<Student> students) {
        long count = students
                        .stream()
                        .map(Student::getActivities)
                        .flatMap(List::stream)
                        .distinct()
                        .count();
        System.out.println("Count of Distinct activities are as follows: " + count);
    }

    public static void main(String[] args) {
        List<Student> students = StudentDataBase.getAllStudents();
        StreamsOperationsExample.printDistinctActivitiesInSortedOrder(students);
        StreamsOperationsExample.printCountOfDistinctActivities(students);
    }

}
