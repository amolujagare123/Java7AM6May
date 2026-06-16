package CollectionsDemo.ArrayListDemo;

import java.util.ArrayList;

public class ArrayListDemo1 {

    public static void main(String[] args) {

        ArrayList /*<String> */ al = new ArrayList<>();
        al.add(12);
        al.add(22);
        al.add(13);
        al.add(42);
        al.add(15);
        al.add("amol");

        System.out.println(al);
        System.out.println(al.size());

        al.add(67);
        al.add('h');
        al.add(23.56);

        System.out.println(al);
        System.out.println(al.size());
    }
}
