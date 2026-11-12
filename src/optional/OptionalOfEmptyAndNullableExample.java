package optional;

import java.util.Optional;

public class OptionalOfEmptyAndNullableExample {

    private static void ofNullable() {
        System.out.println("================Executing ofNullable() ==========");
        Optional<String> stringOptional = Optional.ofNullable("Hello");
        System.out.println(stringOptional.get());
    }

    private static void of() {
        System.out.println("================Executing of() ==========");
        Optional<String> stringOptional = Optional.of("Hello");
        System.out.println(stringOptional.get());
    }

    private static void empty() {
        System.out.println("================Executing empty() ==========");
        System.out.println(Optional.empty());
    }


    public static void main(String[] args) {
        OptionalOfEmptyAndNullableExample.ofNullable();
        OptionalOfEmptyAndNullableExample.of();
        OptionalOfEmptyAndNullableExample.empty();
    }

}
