package streams.parallelstream;

import java.util.function.Supplier;
import java.util.stream.IntStream;

public class ParallelStreamExample {

    private static long checkPerformanceResult(Supplier<Integer> supplier, int numOfTimes) {
        long startTime = System.currentTimeMillis();
        for(int i=0; i<numOfTimes;i++) {
            supplier.get();
        }
        long endTime = System.currentTimeMillis();
        return endTime-startTime;
    }

    private static int sumSequentialStream() {
        return IntStream.rangeClosed(1, 100000).sum();
    }

    private static int sumParallelStream() {
        return IntStream.rangeClosed(1, 100000).parallel().sum();
    }


    public static void main(String[] args) {
        System.out.println("Number of Processors available: " + Runtime.getRuntime().availableProcessors());
        System.out.println("Sequential Stream result: " + (ParallelStreamExample.checkPerformanceResult(ParallelStreamExample::sumSequentialStream, 20)));
        System.out.println("Parallel Stream result: " + ParallelStreamExample.checkPerformanceResult(ParallelStreamExample::sumParallelStream, 20));
    }

}
