package streams;

import java.util.Arrays;
import java.util.List;

public class StreamMinMaxExample {

    private static void findMaxValue(List<Integer> numbers) {
        System.out.println("Max value is : " +numbers.stream().reduce((x,y) -> x>y? x:y).get());
    }

    private static void findMinValue(List<Integer> numbers) {
        System.out.println("Min value is : " +numbers.stream().reduce((x,y) -> x<y? x:y).get());
    }


    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(6,7,8,9,10);
        StreamMinMaxExample.findMaxValue(numbers);
        StreamMinMaxExample.findMinValue(numbers);
    }

}
