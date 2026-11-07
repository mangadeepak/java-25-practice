package functionalprogramming;

import java.util.List;

public class FunctionalProgrammingRunner {

    public static void main(String[] args) {
        List<String> list = List.of("Applle", "Banana", "Cat", "Dog", "Bat");
        System.out.println("Results of printWithFP() as follows: ");
        printWithFP(list);
        System.out.println("===================================");
        System.out.println("Results of printWithFPWithFiltering() as follows: ");
        printWithFPWithFiltering(list);
        System.out.println("===================================");

    }

    private static void printWithFP(List<String> list) {
        list.stream().forEach(element -> System.out.println(element));
    }

    private static void printWithFPWithFiltering(List<String> list) {
        list.stream()
            .filter(element -> element.endsWith("at"))
            .forEach(element -> System.out.println(element));
    }

}
