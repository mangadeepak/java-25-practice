package streams.parallelstream;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ParallelStreamBoxedExample {

    private static void sequentialSum(List<Integer> numbers) {
        long startTime = System.currentTimeMillis();
        numbers
            .stream()
            .reduce(0, (x,y) -> x+y);
        long endTime = System.currentTimeMillis();   
        System.out.println("Time taken for sequential stream : " + (endTime-startTime));
    }

    private static void parallelSum(List<Integer> numbers) {
        long startTime = System.currentTimeMillis();
        numbers
            .parallelStream()
            .reduce(0, (x,y) -> x+y);//performing Unboxing from integer to int
        long endTime = System.currentTimeMillis();   
        System.out.println("Time taken for parallel stream : " + (endTime-startTime));
        
    }

    public static void main(String[] args) {
        System.out.println("This is the example where parallel stream performance is worst than sequential stream. This is because of performing Unboxing from integer to int by reduce()");
        List<Integer> numbers = IntStream
                                    .rangeClosed(1, 10000)
                                    .boxed()
                                    .collect(Collectors.toList());
        ParallelStreamBoxedExample.sequentialSum(numbers);
        ParallelStreamBoxedExample.parallelSum(numbers);
    }

}
