package patternmatching;

public class PatternMatchingExample {

    private static String patternMatchingUsingInstanceOf(Object obj) {
        if(obj instanceof String s) {
            return "String :" + s;
        } else if(obj instanceof Integer i) {
            return "Integer : " + i;
        }
        return "The value entered is niether a String nor an Integer.";
    }

    private static String patternMatchingUsingSwitch(Object obj) {
        return switch(obj) {
            case String s -> "String :" + s;
            case Integer i -> "Integer : " + i;
            case null, default -> "The value entered is niether a String nor an Integer.";
        };
    }

    public static void main(String[] args) {
        IO.println("========= Pattern matching using instanceof =============");
        IO.println(PatternMatchingExample.patternMatchingUsingInstanceOf("Hello World"));
        IO.println(PatternMatchingExample.patternMatchingUsingInstanceOf(10));
        IO.println(PatternMatchingExample.patternMatchingUsingInstanceOf(null));
        IO.println("========= Pattern matching using switch =============");
        IO.println(PatternMatchingExample.patternMatchingUsingSwitch("Hello World"));
        IO.println(PatternMatchingExample.patternMatchingUsingSwitch(10));
        IO.println(PatternMatchingExample.patternMatchingUsingSwitch(null));
    }

}
