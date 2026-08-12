public class MultiplicationTable {

    public static void multiplicationTable(int n)
    {
        for( int i = 1 ; i <= 10 ; i++)
        {
            System.out.println(i+" * "+ n +"=" + (i*n));

        }
    }
    public static void main(String args[])
    {
        multiplicationTable(10);
    }
    
}

/*
import java.util.stream.IntStream;

public static void multiplicationTable(int n) {
    IntStream.rangeClosed(1, 10)
             .forEach(i ->
                 System.out.println(i + " * " + n + " = " + (i * n))
             );
}
*/