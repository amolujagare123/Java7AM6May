package Arrays;

public class StringArray {

    public static void main(String[] args) {

        String[] stArr = new String[5];

        stArr[0] = "Anand Padashetti";
        stArr[1] = "Anirudha Gawade";
        stArr[2] = "Dhananjay Jadhav";
        stArr[3] = "Jasbeen";
        stArr[4] = "Ravisankar Kasaraneni";

        for (int i=0; i< stArr.length ; i++)
            System.out.println(stArr[i]);

        for(String str : stArr)
            System.out.println(str);
    }
}
