

import java.util.Arrays;
import java.util.List;

public class ReverseOrderOfWords {

    public static void reverseOrderOfWords(String sentence)
    {
        String reverse = "";
        List<String> words = Arrays.asList(sentence.split(" "));

        for( int i = words.size() -1 ; i >=0 ; i--)
        {
            reverse += words.get(i) + " ";
        }

        System.out.println("The reversed string is "+ reverse);
    }

    public static void main( String args[])
    {
        reverseOrderOfWords("Am Learning Java");
    }
    
}
