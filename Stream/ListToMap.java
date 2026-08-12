import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ListToMap {
    public static void main(String[] args) {
    List<String> names = List.of("Alice", "Bob", "Charlie", "David", "Eve");
    Map<String, String> map = names.stream()
        .collect(Collectors.toMap(
                name -> name,
                name -> name
        ));

System.out.println(map);
}
}

