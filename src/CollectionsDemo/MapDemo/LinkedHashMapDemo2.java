package CollectionsDemo.MapDemo;

import java.util.LinkedHashMap;

public class LinkedHashMapDemo2 {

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

        System.out.println(lhm.get(109));

        //lhm.remove(109);
        lhm.remove(109);

        System.out.println(lhm);



    }
}
