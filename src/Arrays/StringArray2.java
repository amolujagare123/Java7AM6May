package Arrays;

public class StringArray2 {

    public static void main(String[] args) {

        String[] stArr = {"Anand Padashetti"
        ,"Anirudha Gawade"
        ,"Dhananjay Jadhav"
        ,"Jasbeen",
         "Ravisankar Kasaraneni"};

        for (int i=0; i< stArr.length ; i++)
            System.out.println(stArr[i]);

        for(String str : stArr)
            System.out.println(str);
    }
}
