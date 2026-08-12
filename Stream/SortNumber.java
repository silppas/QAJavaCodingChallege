import java.util.ArrayList;
import java.util.List;

public class SortNumber {

    public static void main(String args[])
    {
        List<Integer> list = new ArrayList<>(List.of(1,2,3,4,5,67,7,8,9));
        list.stream().sorted().forEach(System.out::println);

    }
    
}
