package streams;

import java.util.Random;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class StreamOfGenerateIterateExample {

    public static void main(String[] args) {

        //of() example
        Stream<String> streamOfString = Stream.of("Adam", "Dan", "Julie");
        streamOfString.forEach(System.out::println);

        //iterate() example
        Stream.iterate(1, x-> x*2).limit(10).forEach(System.out::println);

        //generate() example
        Supplier<Integer> intSupplier = new Random()::nextInt;
        Stream.generate(intSupplier).limit(5).forEach(System.out::println);

    }

}
