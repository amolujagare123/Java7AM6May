package CollectionsDemo.ArrayListDemo;

import java.util.ArrayList;

public class ArrayListRemoveIfDemo2 {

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

        // remove all the strings starts with 'a'

      //  al.removeIf(str -> str.startsWith("a"));
       // al.removeIf(str -> str.charAt(0)=='a');
        // remove all the strings having length less than 5
        al.removeIf(str -> str.length()<5);

        System.out.println(al);






    }
}
