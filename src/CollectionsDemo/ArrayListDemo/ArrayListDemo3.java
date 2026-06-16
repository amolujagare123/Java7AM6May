package CollectionsDemo.ArrayListDemo;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListDemo3 {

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


        ArrayList  <String>   al2 = new ArrayList<>();

        System.out.println(al2);

        al2.addAll(al);

        System.out.println(al2);



    }
}
