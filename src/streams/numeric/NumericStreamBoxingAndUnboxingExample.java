package streams.numeric;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class NumericStreamBoxingAndUnboxingExample {

    private static List<Integer> boxing() {
        System.out.println("============ Executing boxing() ===================");
        return IntStream.rangeClosed(1, 10).boxed().collect(Collectors.toList());
        
    }

    private static int unBoxing(List<Integer> integerList) {
        System.out.println("============ Executing unboxing() ===================");
        return integerList.stream().mapToInt(Integer::intValue).sum();
    }


    public static void main(String[] args) {
        List<Integer> list = NumericStreamBoxingAndUnboxingExample.boxing();
        System.out.println(list);
        System.out.println("Sum of above numbers is : "+unBoxing(list));

    }

}
