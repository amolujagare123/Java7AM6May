package CollectionsDemo.VectorDemo;

import java.util.Vector;

public class VectorDemo {

    public static void main(String[] args) {

        Vector <String> v = new Vector<>(); // 10
        System.out.println("size="+v.size()); // 0
        System.out.println("capacity="+v.capacity()); // 10


        v.add("amol");
        v.add("rahul");
        v.add("rohit");
        v.add("vaishali");
        v.add("rachita");
        v.add("sneha");
        v.add("akash");
        v.add("priya");
        v.add("priya");
        v.add("priya");
        v.add("priya");
        v.add("amol");
        v.add("rahul");
        v.add("rohit");
        v.add("vaishali");
        v.add("rachita");
        v.add("sneha");
        v.add("sneha");
        v.add("akash");
        v.add("priya");
        v.add("priya");

        System.out.println("size="+v.size()); // 21
        System.out.println("capacity="+v.capacity()); //  40

        System.out.println(v);
    }
}
