package functionalprogramming;

import java.util.List;

public class FPNumberRunner {

    public static void main(String[] args) {

        List<Integer> list = List.of(4,6,8,13,3,15);
        System.out.println("Sum of numbers (FP): " + sumOfNumbersFP(list));
        System.out.println("Sum of odd numbers (FP): " + sumOfOddNumbersFP(list));
    }

    private static int sumOfNumbersFP(List<Integer> list) {
        return list.stream().reduce(0, (number1, number2) -> number1 + number2);
    }

    private static int sumOfOddNumbersFP(List<Integer> list) {
        return list.stream().filter(n -> n % 2 != 0).reduce(0, (number1, number2) -> number1 + number2);
    }

}
