
import java.util.Arrays;
import java.util.List;

public class ReverseEachWord {

    public static void reverseEachWord(String sentence)
    {

        List<String> words = Arrays.asList(sentence.split(" "));
        String reverse = "";
        for( String word : words)
        {
            for(int i = word.length() - 1 ; i >= 0 ; i --)
            {
                reverse+=word.charAt(i);

            }
            reverse+=" ";
        }
        System.out.println("The reversed string is "+ reverse);


    }

    public static void main( String args[])
    {
        reverseEachWord("Am Learning Java");
    }
    
}
