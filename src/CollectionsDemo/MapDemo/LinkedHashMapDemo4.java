package CollectionsDemo.MapDemo;

import java.util.LinkedHashMap;

public class LinkedHashMapDemo4 {

    public static void main(String[] args) {

        LinkedHashMap<Integer,String> lhm = new LinkedHashMap<>();

        System.out.println(lhm.isEmpty()); // tru

        lhm.put(102,"amol");
        lhm.put(132,"rahul");
        lhm.put(105,"vaishali");
        lhm.put(172,"radhika");
        lhm.put(109,"preeti");
        lhm.put(159,"preeti");
        lhm.put(169,"preeti");
        System.out.println(lhm.isEmpty()); // false
        System.out.println(lhm);
        System.out.println(lhm.size());

        lhm.clear();

        System.out.println(lhm);






    }
}
