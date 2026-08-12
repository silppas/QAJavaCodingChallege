public class OddOrEven {
    public void oddOrEvenCheck( int num)
 {
    System.out.println(num % 2 == 0 ? "Even" : "Odd");
 }
 public static void main(String[] args )
 {
    OddOrEven obj = new OddOrEven();
    obj.oddOrEvenCheck(10);
 }

}
