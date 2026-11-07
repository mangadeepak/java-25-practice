package functionalprogramming.lambda;

import java.util.function.Consumer;

public class LambdaVariable1 {

    public static void main(String[] args) {
        int num = 0;
        Consumer<Integer> c1 = num1 -> System.out.println(num);
    }

}
