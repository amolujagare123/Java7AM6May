package Methods;

public class MethodsArguments {

    int a ;
    int b;

    void addition() // method with no parameter
    {
        int c = a + b;
        System.out.println(c);
    }

    void addition2(int x) // method with single parameter
    {
        int c = a + x;
        System.out.println(c);
    }

    void addition3(int x,int y) // method with multiple parameter
    {
        int c = y + x;
        System.out.println(c);
    }

    void addition4(int x,int y, int z) // method with multiple parameter
    {
        int c = y + x + z;
        System.out.println(c);
    }

    void addition5(int x,double y, int z) // method with multiple parameter
    {
        double c = y + x + z;
        System.out.println(c);
    }

    void addition6(String x,String y) // method with multiple parameter
    {
        String c = y + x;
        System.out.println(c);
    }

    void myParameters(int rno,String name)
    {
        System.out.println("rno="+rno);
        System.out.println("name="+name);
    }

    void addition6(int[] a)
    {
        int sum = 0;
        for (int i=0;i<a.length;i++)
            sum = sum + a[i];

        System.out.println(sum);
    }

    void printMyArray(String[][] stArr)
    {
        for(int i=0 ; i<stArr.length ;i++)
        {
            for (int j=0 ; j< stArr[0].length ; j++)
            {
                System.out.print(stArr[i][j]+"\t");
            }

            System.out.println();
        }

    }

    public static void main(String[] args) {
        MethodsArguments ob = new MethodsArguments();
        ob.addition();
        ob.addition2(2);
        ob.addition3(3,4);
        ob.addition4(34,45,67);
        ob.addition5(34,6.7,11);

        int[] x = {11,23,45,77,88,9,11,3};
        ob.addition6(x);

        String[][] names = {
                {"Amit", "Priya", "Rahul"},
                {"Sneha", "Rohan", "Pooja"},
                {"Vikram", "Neha", "Karan"}
        };

        ob.printMyArray(names);

        ob.myParameters(23,"Roshan");
    }

}
