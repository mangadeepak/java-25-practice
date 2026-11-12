package defaults;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class DefaultMethodsExample {

    public static void main(String[] args) {
        List<String> stringList = Arrays.asList("Adam", "Jenny", "Alex", "Dan", "Mike", "Eric");
        System.out.println("=========== Prior Java 8 ==========");
        Collections.sort(stringList);
        System.out.println(stringList);

        List<String> stringList1 = Arrays.asList("Adam", "Jenny", "Alex", "Dan", "Mike", "Eric");
        System.out.println("=========== Java 8 Approach ==========");
        stringList1.sort(Comparator.naturalOrder());
        stringList1.sort(Comparator.reverseOrder());
        System.out.println(stringList1);

    }

}
