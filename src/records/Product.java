package records;

import java.math.BigDecimal;

public record Product(String name, BigDecimal cost, String type) {

    public Product {

        if(name==null || name.isBlank()) {
            throw new IllegalArgumentException("Name is not valid.");
        }

        if(cost.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Cost is not valid.");
        }

    }

    public Product(String name, BigDecimal cost) {
        this(name, cost, "GENERAL");
    }

}
