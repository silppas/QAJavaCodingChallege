
import java.util.Comparator;
import java.util.List;

public class FindSecondLargestNumber {
    

    public static void findSecondLargerst(List<Integer> numbers)
    {
        numbers.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst().ifPresent(System.out::println);
    }

    public static void main(String args[])
    {
        List<Integer> list = List.of(2,4,5,6,7,10,11,23,45,67,89);
        findSecondLargerst(list);
    }
}
