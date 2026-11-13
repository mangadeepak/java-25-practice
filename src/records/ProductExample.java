package records;

import java.math.BigDecimal;

public class ProductExample {

    private static void validation_V1() {
        try {
            var product = new Product("", new BigDecimal(999.99), "Electronics");
            System.out.println(product.name());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void validation_V2() {
        try {
            var product = new Product("Adam", new BigDecimal(-999.99), "Electronics");
            System.out.println(product.name());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void customConstructor() {
        try {
            var product = new Product("Adam", new BigDecimal(999.99));
            System.out.println(product.type());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        var product = new Product("IPhone", new BigDecimal(999.99), "Electronics");
        IO.println(product);
        IO.println("Product Name is: " + product.name());

        ProductExample.validation_V1();
        ProductExample.validation_V2();

        ProductExample.customConstructor();
    }

}
