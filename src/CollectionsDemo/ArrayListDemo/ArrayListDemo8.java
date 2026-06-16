package CollectionsDemo.ArrayListDemo;

import java.util.ArrayList;

public class ArrayListDemo8 {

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


        ArrayList  <Integer>  al2 = new ArrayList<>();
        al2.add(12);
        al2.add(13);
        al2.add(67);
        al2.add(123);
        al2.add(133);
        al2.add(143);
        al2.add(153);

        System.out.println(al2);

        al2.removeAll(al);

        System.out.println(al2);




    }
}
