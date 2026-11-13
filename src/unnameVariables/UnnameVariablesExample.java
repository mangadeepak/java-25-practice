import patternmatching.recordpatternMatch.AnimalService;
import patternmatching.recordpatternMatch.Cat;

void main() {
    List<String> list = List.of("2", "hello", "4");
    list.stream().map(s -> unnamedVariableAsException(s)).toList().forEach(IO::println);
    unnameVariableInLambda(Map.of("Cat", "Kitty", "Dog", "Scooby"));
    IO.println(new AnimalService().retrieveNameUsingPatternMatchingOfUnnamedVariables(new Cat("Kitty", "Black")));
}

private Integer unnamedVariableAsException(String s) {
    IO.println("===== Executing unnamedVariableAsException() =======");
    try{
        return Integer.parseInt(s);
    } catch(Exception _) {
        IO.println("Not a valid integer : " + s);
        return null;
    }
}

private void unnameVariableInLambda(Map<String, String> map) {
    IO.println("===== Executing unnameVariableInLambda() =======");
    map.forEach((key, _) -> IO.print(key + "\t"));
    IO.println();
}