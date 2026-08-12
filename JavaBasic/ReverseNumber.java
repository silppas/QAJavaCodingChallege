public class ReverseNumber {

    public static void reverseNumber(int num)
    {
        int reverse = 0  ; 
        int orginalNum = num ; 
        while(num>0)
        {
    
            reverse = reverse*10 + num%10 ;
            num = num/10 ;
    
        }
        System.out.println("Reverse of " + orginalNum + " is " + reverse);
    }
    /*
    public static void reverseNumber(int num) {
    String reverse = new StringBuilder(String.valueOf(num))
            .reverse()
            .toString();

    System.out.println("Reverse of " + num + " is " + reverse);
}
     */

    public static void main(String args[])
    {
        reverseNumber(1596);

    }
    
}
