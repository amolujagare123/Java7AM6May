package ExceptionHandling;

public class ThrowDemo {

    void checkNumber(int i)
    {
        if(i>=1 && i<=10)
            System.out.println("we are safe");
        else
            throw new RuntimeException("We are in danger");
    }

    public static void main(String[] args) {

        int a = 17;
        System.out.println("a="+6);

        ThrowDemo ob = new ThrowDemo();
        ob.checkNumber(a);

        System.out.println("End of the program");
    }
}
