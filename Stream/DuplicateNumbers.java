import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class DuplicateNumbers {

    public static void main(String[] args) {

        List<Integer> numbers =
                Arrays.asList(1, 2, 2, 3, 3, 3, 4, 5, 5, 6);

        Map<Integer, Long> count = numbers.stream()
                .collect(Collectors.groupingBy(
                        n -> n,
                        Collectors.counting()
                ));

        count.entrySet().stream()
                .filter(entry -> entry.getValue() > 1)
                .forEach(entry ->
                        System.out.println(entry.getKey() + " = " + entry.getValue()));
    }
}