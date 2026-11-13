package patternmatching.recordpatternMatch;


public class AnimalService {
    public String retrieveNameNormal(Animal animal) {
        return switch(animal) {
            case Cat cat -> Cat.class + " : "+ cat.name();
            case Dog dog -> Dog.class + " : "+ dog.name();
            case null -> "Not a valid input";
        };
    }

    public String retrieveNameWithRecordPattern(Animal animal) {
        return switch(animal) {
            case Cat(var name, @SuppressWarnings("unused") var color) -> Cat.class + " : "+ name;
            case Dog(var name, @SuppressWarnings("unused") var color) -> Dog.class + " : "+ name;
            case null -> "Not a valid input";
        };
    }

    public String retrieveNameWithGaurdedPattern(Animal animal) {
        return switch(animal) {
            case Cat(var name, @SuppressWarnings("unused") var color) when name == null -> Cat.class + " : "+ "";
            case Cat(var name, @SuppressWarnings("unused") var color) -> Cat.class + " : "+ name;
            case Dog(var name, @SuppressWarnings("unused") var color) when name == null -> Dog.class  + " : "+ "";
            case Dog(var name, @SuppressWarnings("unused") var color) -> Dog.class + " : "+ name;
            case null -> "Not a valid input";
        };
    }

    public String retrieveNameUsingPatternMatchingOfUnnamedVariables(Animal animal) {
        IO.println("======= Executing retrieveNameUsingPatternMatchingOfUnnamedVariables() ==========");
        return switch(animal) {
            case Cat(var name, var _) when name == null -> Cat.class + " : "+ "";
            case Cat(var name, var _) -> Cat.class + " : "+ name;
            case Dog(var name, var _) when name == null -> Dog.class  + " : "+ "";
            case Dog(var name, var _) -> Dog.class + " : "+ name;
            case null -> "Not a valid input";
        };
    }
}