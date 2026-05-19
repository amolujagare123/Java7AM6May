package Arrays;

public class TwoDimentionalArray {
    public static void main(String[] args) {

        int[][] a = new int[4][3];

        a[0][0] = 23;
        a[0][1] = 24;
        a[0][2] = 23;

        a[1][0] = 43;
        a[1][1] = 44;
        a[1][2] = 43;

        a[2][0] = 27;
        a[2][1] = 34;
        a[2][2] = 13;

        a[3][0] = 1;
        a[3][1] = 9;
        a[3][2] = 3;

        int row = a.length;
        int col = a[0].length;

        for(int i=0 ; i<a.length ;i++)
        {
            for (int j=0 ; j< a[0].length ; j++)
            {
                System.out.print(a[i][j]+"\t");
            }

            System.out.println();
        }




    }
}
