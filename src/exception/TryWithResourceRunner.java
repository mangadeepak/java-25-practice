package exception;

import java.util.Scanner;

public class TryWithResourceRunner {

    public static void main(String[] args) {
        //No need to write finally as Scanner class itself implements to AutoClosable
        //try with resources close the scanner itself because of AutoClosable interface
        try(Scanner scanner = new Scanner(System.in)) {
            System.out.println("Enter any number : ");
            int number = scanner.nextInt();
            System.out.println(number);
        }
    }

}
