import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class GreaterThanNumber {

    public static void greaterThanNumber(Set<Integer> list , int num)
    {
        List<Integer> greaterList = list.stream().filter(n-> n>num).collect(Collectors.toList());
        greaterList.forEach(n-> System.out.println(n));
    }

    public static void main(String args[])
    {
        Set<Integer> set = new HashSet<>(Arrays.asList(2,4,5,6,7,10,11,23,45,67,89));
        greaterThanNumber(set,10);
       
    }
    
}
