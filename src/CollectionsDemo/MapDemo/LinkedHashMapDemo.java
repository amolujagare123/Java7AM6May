package CollectionsDemo.MapDemo;

import java.util.HashMap;
import java.util.LinkedHashMap;

public class LinkedHashMapDemo {

    public static void main(String[] args) {

        LinkedHashMap<Integer,String> lhm = new LinkedHashMap<>();

        lhm.put(102,"amol");
        lhm.put(132,"rahul");
        lhm.put(105,"vaishali");
        lhm.put(172,"radhika");
        lhm.put(109,"preeti");
        lhm.put(159,"preeti");
        lhm.put(169,"preeti");


        System.out.println(lhm);

        LinkedHashMap<Integer,String> lhm2 = new LinkedHashMap<>();
        System.out.println(lhm2);

        lhm2.putAll(lhm);

        System.out.println(lhm2);


    }
}
