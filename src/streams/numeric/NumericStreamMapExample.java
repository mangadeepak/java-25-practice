package streams.numeric;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class NumericStreamMapExample {

    private static List<Integer> mapToObject() {
        return IntStream
            .rangeClosed(1, 5)
            .mapToObj((i) -> {
                return Integer.valueOf(i);
            })
            .collect(Collectors.toList());
    }

    private static long mapToLong() {
        return IntStream
            .rangeClosed(1, 5)
            .mapToLong((i) -> i)
            .sum();
    }

    private static double mapToDouble() {
        return IntStream
            .rangeClosed(1, 5)
            .mapToDouble((i) -> i)
            .sum();
    }

    public static void main(String[] args) {
        System.out.println("Result of maptoObj(): "+ NumericStreamMapExample.mapToObject());
        System.out.println("Result of maptoLong(): "+ NumericStreamMapExample.mapToLong());
        System.out.println("Result of maptoLong(): "+ NumericStreamMapExample.mapToDouble());
    }

}
