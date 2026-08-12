public class SwapNumbers {
     int a ;
    int b ;
    public void swapNumber(int c , int d)
    {
        a= c ; b = d;
        a=a+b;
        b = a-b;
        a=a-b;
        System.out.println("After swapping: a = " + a + ", b = " + b);
    }
    public static void main(String[] arg)
    {
        SwapNumbers obj = new SwapNumbers();
        obj.swapNumber(10,20);
        
    }

}
