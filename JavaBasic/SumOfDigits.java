public class SumOfDigits {

    public static void sumOfDigits(int num)
    {
        int originalNum = num ;
        int sum = 0 ; 
        while(num >0)
        {
            sum+=num%10;
            num=num/10;
        }
        System.out.println("Sum of digits in " + originalNum + " is " + sum);
    }
    public static void main(String args[])
    {
        sumOfDigits(1526);
    }
    
}
