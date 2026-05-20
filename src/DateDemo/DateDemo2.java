package DateDemo;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DateDemo2 {

    public static void main(String[] args) throws ParseException {

        // String into Date

        String dateStr = "22/12/2025";
        SimpleDateFormat sd = new SimpleDateFormat("dd/MM/yyyy");
        Date date = sd.parse(dateStr);
        System.out.println("dateStr="+dateStr);

        System.out.println("date="+date);

        String dateStr0= "23-June-2016" ;
        SimpleDateFormat sd0 = new SimpleDateFormat("dd-MMMM-yyyy");
        Date date0 = sd0.parse(dateStr0);
        System.out.println("dateStr0="+dateStr0);
        System.out.println("date0="+date0);

        String dateStr1= "23 | June 16  8:34" ;

    }
}
