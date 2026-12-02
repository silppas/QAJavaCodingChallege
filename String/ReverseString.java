
public class ReverseString
{
    
    public void reverseString(String word)
    {
        String reverse = "";
        for(int i = word.length() -1 ; i >=0 ; i-- )
        {
            reverse+= word.charAt(i) ;
        }

        System.out.println("The reversed string is "+ reverse);
        /*
        StringBuilder string = new StringBuilder("String");
        string.reverse()
        */

    }


    public static void main(String args[])
    {
        ReverseString obj =new ReverseString();
        obj.reverseString("Am learning Java");
        //reverseString("Am learning Java");
        //new ReverseString().reverseString("Am learning Java");
    }
}

/* 
Note : 
1. If we are creating object only to call one method then we can use anonimous object to call the method .The method should not be a static method.
2. If the method is static then we can call the method directly without creating object of the class if we are calling the method inside the same class.
3. We can call the method by creating the object of the class and then calling the method using the object reference. then also the method should not be static 
4. We need to use classname.methodname to call the static method from another class.
*/