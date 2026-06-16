package CollectionsDemo.ArrayListDemo;

import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;

public class ArrayListDemo2 {

    public static void main(String[] args) {

        ArrayList  <String>   al = new ArrayList<>();

        al.add("amol");
        al.add("rahul");
        al.add("rohit");
        al.add("vaishali");
        al.add("rachita");
        al.add("sneha");
        al.add("akash");
        al.add("priya");
        al.add("neha");
        al.add("vikram");

        System.out.println(al);
        System.out.println(al.size());

        System.out.println(al.get(5));

        System.out.println("using for loop");

        for (int i=0 ; i<al.size() ;i++)
            System.out.println(al.get(i));

        System.out.println("using for each loop");

        for(String str : al)
            System.out.println(str);


        System.out.println("using Iterator");

        Iterator itr = al.iterator();

        while (itr.hasNext())
            System.out.println(itr.next());



    }
}
