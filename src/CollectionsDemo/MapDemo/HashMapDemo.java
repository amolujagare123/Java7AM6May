package CollectionsDemo.MapDemo;

import java.util.HashMap;

public class HashMapDemo {

    public static void main(String[] args) {

        HashMap hm = new HashMap();

        hm.put(102,"amol");
        hm.put(132,"rahul");
        hm.put(105,"vaishali");
        hm.put(172,"radhika");
        hm.put(109,"preeti");
        hm.put('g',true);
        hm.put(12.44,123);
        hm.put("amol",'g');

        System.out.println(hm);
    }
}
