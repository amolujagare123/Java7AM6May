package Methods;

public class MethodsReturningValues {


    int myMethod()
    {
        int a = 10;
        return a;
    }

    String reverseString(String str)
    {
        String temp = "";

        for (int i= (str.length()-1) ; i>=0 ; i-- )
        {
            temp = temp + str.charAt(i);
        }

        return temp;
    }

    int[] getMyArrayWithSquare(int[] arr)
    {
        int[] a = new int[arr.length];

        for (int i=0;i<arr.length ; i++)
            a[i] = arr[i] * arr[i];

        return a;
    }

    String[][] reverseAllStrings(String[][] stArr)
    {
        for (int i =0;i<stArr.length;i++)
        {
            for (int j=0;j< stArr.length; j++)
                {
                    stArr[i][j] = reverseString(stArr[i][j]);
                }
        }

        return stArr;
    }


    public static void main(String[] args) {


        int x ;
        x = 6 ;

        System.out.println(x);
        int y = x;
        System.out.println(y);

        MethodsReturningValues ob = new MethodsReturningValues();

        ob.myMethod();  // 10

        System.out.println(ob.myMethod());

        int value = ob.myMethod();

        System.out.println(value);

        String myString = ob.reverseString("sarika is in IT");
        System.out.println("myString="+myString);

        int[] myArray = {1,2,3,4,5,6,7,8,9};

        int[] squareArray = ob.getMyArrayWithSquare(myArray);

        for (int val : squareArray)
            System.out.println(val);

        String[][] names = {
                {"Amit", "Priya", "Rahul"},
                {"Sneha", "Rohan", "Pooja"},
                {"Vikram", "Neha", "Karan"}
        };

        String[][] namesRev = ob.reverseAllStrings(names);

        for (int i =0;i<namesRev.length;i++)
        {
            for (int j=0;j< namesRev.length; j++)
            {
                System.out.print(namesRev[i][j] +"\t");
            }
            System.out.println();
        }
    }
}
