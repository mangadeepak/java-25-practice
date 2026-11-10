package streams;

import java.util.Arrays;
import java.util.List;

public class StreamLimitAndSkipExample {

    private static void limit(List<Integer> numbers) {
        System.out.println("====== Executing limit() =================");
        System.out.println("Sum of numbers after limiting upto 2 elements: " +numbers.stream().limit(2).reduce((x,y) -> x+y).get());
    }

    private static void skip(List<Integer> numbers) {
        System.out.println("====== Executing skip() =================");
        System.out.println("Sum of numbers after skipping 3 elements: " + numbers.stream().skip(3).reduce((x,y) -> x+y).get());
    }

    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(6,7,8,9,10);
        StreamLimitAndSkipExample.limit(numbers);
        StreamLimitAndSkipExample.skip(numbers);
    }

}
