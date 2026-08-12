import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class MinNumber {

    public static void minNumber(Set<Integer> numbers)
    {
        //numbers.stream().min((a,b)->a.compareTo(b)).ifPresent(System.out::println);
        numbers.stream().min(Integer::compareTo).ifPresent(System.out::println);
    }
    public static void main(String args[])
    {
        Set<Integer> set = new HashSet<>(Arrays.asList(2,4,5,6,7,10,11,23,45,67,89));
        minNumber(set);
       
    }
    
}
