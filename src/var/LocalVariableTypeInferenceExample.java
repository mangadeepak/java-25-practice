import java.util.List;
import java.util.Map;

public String transform(String name) {
    return name.toUpperCase();
}

void main() {

    var list = List.of("adma", "dilip");
    IO.println("List : " + list);

    for(var name: list) {
        IO.println(name);
    }

    var map = Map.ofEntries(Map.entry("a", List.of("adma", "alex")), Map.entry("b", List.of("dilip", "don")));
    IO.println("Map : " + map);
    map.forEach((s, strings) -> System.out.println(strings));


    var stringAfterTransform = transform("deepak");
    IO.println(stringAfterTransform);

    IO.println("============ Limitation of var ===========");
    IO.println("1. You can't assign null value to var.");
    IO.println("2. Var can't be used as Class variable.");
    IO.println("3. You can't change the data type of var. Eg: Initially var contains String and later on int value assigned in var");
    IO.println("4. Function parameter can't be of var type");
    IO.println("NOTE: var is not the reserved world hence you can use it for reference variable. Eg: var var= 3;");
    
}
