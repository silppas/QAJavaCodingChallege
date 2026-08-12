import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CountDuplicateNumber {
    
    public static void countDuplicateNumbers(List<Integer> number)
    {
        int listCount = number.size();
        long uniqueCount = number.stream().distinct().count();
        System.out.println("Number of duplicate numbers: " + (listCount - uniqueCount));
    }
    public static void main(String args[])
    {
        List<Integer> list=  new ArrayList<>(Arrays.asList(1,2,2,3,4,4,5,6,7,8,9,9));
        countDuplicateNumbers(list);
    }
}
