package functionalprogramming.lambda;

import java.util.function.Consumer;

public class LambdaVariable1 {

    public static void main(String[] args) {
        int num = 0;
        Consumer<Integer> c1 = num1 -> System.out.println(num);
        c1.accept(5);
        //NOTE: In lambda expresssion num will take value from "int num = 0"
    }

}
