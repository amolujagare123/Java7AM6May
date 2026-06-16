package CollectionsDemo.ArrayListDemo;

import java.util.ArrayList;

public class ArrayListDemo6 {

    public static void main(String[] args) {

        ArrayList  <String>   al = new ArrayList<>();
        System.out.println(al.isEmpty());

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

      //  al.remove(4);
        al.remove("neha");

        System.out.println(al);






    }
}
