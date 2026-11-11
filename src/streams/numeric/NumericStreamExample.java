package streams.numeric;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

public class NumericStreamExample {

    private static void sumOfNumbers(List<Integer> integerList) {
        //Here unboxing of Integer into int will be done
        System.out.println("========= Executing sumOfNumbers() ===================");
        System.out.println(integerList.stream().reduce((x,y) -> x+y).get());
    }

    private static void sumOfNumbersInStreams() {
        System.out.println("========= Executing sumOfNumbersInStreams() ===================");
        System.out.println(IntStream.rangeClosed(1,6).sum());
    }

    public static void main(String[] args) {
        List<Integer> integerList = Arrays.asList(1,2,3,4,5,6);
        NumericStreamExample.sumOfNumbers(integerList);
        NumericStreamExample.sumOfNumbersInStreams();
    }

}
