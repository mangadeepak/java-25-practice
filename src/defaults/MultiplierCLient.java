package defaults;

import java.util.List;

public class MultiplierCLient {

    public static void main(String[] args) {
        List<Integer> numbers = List.of(1,2,3,4,5);
        Multiplier multiplier = new MultiplierImpl();
        multiplier.multiply(numbers);

        System.out.println("========= Examples to show that default method is overrided. =======");
        multiplier.sizeOfNumList(numbers);

        System.out.println("========= Examples to show that static method is not overrided. =======");
        Multiplier.isEmptyList(numbers);
    }

}
