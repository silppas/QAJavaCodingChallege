import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public class DistinctNumbers {
    
    public static void findDistinctNumbers(List<Integer> numbers)
    {
        /*Set<Integer> distinctNumbers = new HashSet<>(numbers);
        distinctNumbers.forEach(System.out::println);*/

        numbers.stream().distinct().forEach(System.out::println);
    }

    public static void main(String args[])
    {
        List<Integer> list=  new ArrayList<>(Arrays.asList(1,2,2,3,4,4,5,6,7,8,9,9));
        findDistinctNumbers(list);
    }

}
