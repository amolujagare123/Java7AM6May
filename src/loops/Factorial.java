package loops;

public class Factorial {

    public static void main(String[] args) {

        int n = 5;
        int mult = 1;

        for (int i=n;i>=1;i--)
        {
           // System.out.println(i);
            mult = mult * i;
        }

        System.out.println("Factorial="+mult);
        // 1 x 5 = 5
        // 5 x 4
        // 5 x 4 x 3
        // 5 x 4 x 3 x 2
        // 5 x 4 x 3 x 2 x 1

    }
}
