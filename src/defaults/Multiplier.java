package defaults;

import java.util.List;

public interface Multiplier {
    public int multiply(List<Integer> numbers);
    
    default int sizeOfNumList(List<Integer> numbers) {
        System.out.println("===== Inside Multiplier.sizeOfNumList() =====");
        if(null == numbers || numbers.isEmpty()) {
            return 0;
        }
        return numbers.size();
    }

    public static boolean isEmptyList(List<Integer> numbers) {
        return (null == numbers || numbers.isEmpty());
    }
}
