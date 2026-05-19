package Arrays;

public class DoubleArrayDemo2 {

    public static void main(String[] args) {

       double [] a= {34.43, 14.11, 44.45, 37.56, 3.1};

        System.out.println("length="+a.length);

        for (int i=0;i<a.length;i++)
            System.out.println(a[i]);

        for(double x : a)
            System.out.println(x);

    }
}
