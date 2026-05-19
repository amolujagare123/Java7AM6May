package Arrays;

public class DoubleArrayDemo {

    public static void main(String[] args) {

        double[] a = new double[5];
        a[0] = 34.34;
        a[1] = 14.11;
        a[2] = 44.45;
        a[3] = 37.56;
        a[4] = 3.1;

        System.out.println("length="+a.length);

        for (int i=0;i<a.length;i++)
            System.out.println(a[i]);

        for(double x : a)
            System.out.println(x);

    }
}
