package streams.parallelstream;

import java.util.stream.IntStream;

class Sum {
    private int total;

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    public void performSum(int input) {
        total+=input;
    }
}

public class ParallelStreamSumExample {

    public static void main(String[] args) {
        Sum sum = new Sum();
        IntStream.rangeClosed(1, 1000).forEach(sum::performSum);
        System.out.println("Sum based on sequential stream: "+ sum.getTotal());

        Sum sum1 = new Sum();
        IntStream.rangeClosed(1, 1000).parallel().forEach(sum1::performSum);
        System.out.println("Sum based on parallel stream: "+ sum1.getTotal());
        System.out.println("On multiple runs you will find that parallel stream sum is changing. This is because the performSum() method is not thread safe and mutiple access at same time hampers result");
    }

}
