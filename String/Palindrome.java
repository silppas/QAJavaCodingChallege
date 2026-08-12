public class Palindrome {

    public static void isPalindrome(String word)
    {
        StringBuilder sBuilder = new StringBuilder(word) ;
        if(sBuilder.reverse().toString().equalsIgnoreCase(word))
        {
            System.out.println("The word is a palindrome");
        }
        else
        {
            System.out.println("The word is not a palindrome");
        }

        /*
        for (int i = 0; i < word.length() / 2; i++) {
        if (word.charAt(i) != word.charAt(word.length() - 1 - i)) {
            palindrome = false;
            break;
        }
    }
         */
    }
    
    public static void main(String args[])
    {
        isPalindrome("malayalam");
    }


}
