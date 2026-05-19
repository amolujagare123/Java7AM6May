package Arrays;

public class IntArrayDemo2 {

    public static void main(String[] args) {

        int[] a = {23,34,56,78,90,22};

        for(int i=0;i< a.length ;i++)
            System.out.println(a[i]);

        System.out.println("-----------");
        for(int x : a)
        {
            System.out.println(x);
        }
    }
}
