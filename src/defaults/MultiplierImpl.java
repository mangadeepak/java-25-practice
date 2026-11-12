package defaults;

import java.util.List;

public class MultiplierImpl implements Multiplier{

    @Override
    public int multiply(List<Integer> numbers) {
        if(numbers.isEmpty()) {
            return -1;
        }
        return numbers.stream().reduce(1, (num1, num2) -> num1*num2);
    }

    public int sizeOfNumList(List<Integer> numbers) {
        System.out.println("===== Inside MultiplierImpl.sizeOfNumList() =====");
        if(null == numbers || numbers.isEmpty()) {
            return 0;
        }
        return numbers.size();
    }
}
