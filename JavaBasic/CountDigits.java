public class CountDigits {
    
    public static void countDigists( int num)
    {
        int originalNum = num ;
        /*int count = 0 ; 
        while(num >0)
        {
            count+=1;
            num=num/10;
        }
        System.out.println("Number of digits in " + originalNum + " is " + count);*/

        String number = String.valueOf(num);
        System.out.println("Number of digits in " + originalNum + " is " + number.length());    }

    public static void main(String args[])
    {
        countDigists(1526);
    }
}
