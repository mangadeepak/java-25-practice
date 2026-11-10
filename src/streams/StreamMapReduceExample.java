package streams;

import java.util.List;

import database.data.Student;
import database.data.StudentDataBase;

public class StreamMapReduceExample {

    private static void calculateTotalNumberOfNotebooks(List<Student> students) {
        System.out.println("============ Executing calculateTotalNumberOfNotebooks() =============");
        System.out.println("Total number of Notebooks are as follows: " +students
                                                                            .parallelStream()
                                                                            .map(Student::getNoteBooks)
                                                                            .reduce((num1, num2) -> (num1+num2))
                                                                            .get());

        System.out.println("Total number of Notebooks are as follows: " +students
                                                                            .parallelStream()
                                                                            .map(Student::getNoteBooks)
                                                                            .reduce(0, Integer::sum));
    }

    public static void main(String[] args) {
        StreamMapReduceExample.calculateTotalNumberOfNotebooks(StudentDataBase.getAllStudents());
    }

}
