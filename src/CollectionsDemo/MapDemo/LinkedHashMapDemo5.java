package CollectionsDemo.MapDemo;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Set;

public class LinkedHashMapDemo5 {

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

        Set keySet = lhm.keySet();
        Collection values = lhm.values();
        Set entrySet = lhm.entrySet();

        System.out.println("Key set="+keySet);
        System.out.println("values="+values);
        System.out.println("entrySet="+entrySet);





    }
}
