package functionalprogramming;

import java.util.List;

public class LambdaBehindTheScreensRunner {

    public static void main(String[] args) {
        List.of(23,43,34,45,36,48).stream().filter(e -> e%2 == 0).forEach(e -> System.out.println(e));

        List.of(23,43,34,45,36,48).stream().mapToLong(e -> e*e).sum();
        
        List.of(23,43,34,45,36,48).stream().filter(element -> element%2 == 0).max(Integer::compare).orElse(0);
    }

}
