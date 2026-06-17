package CollectionsDemo.MapDemo;

import java.util.HashMap;

public class HashMapDemo2 {

    public static void main(String[] args) {

        HashMap<Integer,String> hm = new HashMap<>();

        hm.put(102,"amol");
        hm.put(132,"rahul");
        hm.put(105,"vaishali");
        hm.put(172,"radhika");
        hm.put(109,"preeti");
    //    hm.put(109,"raghav");
        hm.put(159,"preeti");
        hm.put(169,"preeti");
        hm.put(119,null);
        hm.put(168,null);
        hm.put(null,"preeti");
        hm.put(null,"rajesh");


        System.out.println(hm);
    }
}
