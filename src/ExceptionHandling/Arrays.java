package ExceptionHandling;

public class Arrays {

    public static void main(String[] args) {

        int[] a = new int[5];

        try {
            a[0] = 11;
            a[1] = 21;
            a[2] = 13;
            a[3] = 41;
            a[4] = 15;
            a[5] = 61;
        }
        catch (Exception e)
        {
            System.out.println("inside catch");
        }

        for (int i=0;i<a.length;i++)
            System.out.println(a[i]);

        System.out.println("End of the program");
    }
}
