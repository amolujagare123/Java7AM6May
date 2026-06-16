package CollectionsDemo.ArrayListDemo;

import java.util.ArrayList;

public class ArrayListDemo9 {

    public static void main(String[] args) {

        ArrayList  <Integer>  al = new ArrayList<>();
        al.add(12);
        al.add(22);
        al.add(13);
        al.add(42);
        al.add(15);
        al.add(67);
        al.add(26);

        System.out.println(al);
        // remove all elements which are less than 20 )
        // -> Predicate Symbol
       // al.removeIf(a -> a<20 );

        // remove all elements which are odd Numbers

        al.removeIf(a -> a%2 != 0  );


        System.out.println(al);






    }
}
