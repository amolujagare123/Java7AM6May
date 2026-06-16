package CollectionsDemo.ArrayListDemo;

import java.util.ArrayList;

public class ArrayListDemo7 {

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

        Integer i = 67;

        al.remove(i);

        System.out.println(al );
    }
}
