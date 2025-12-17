package Assignments;

import java.util.*;

public class Demo1 {
    public static void main(String[] args) {

       // Map map = new HashMap();

        Map<Integer,Integer>map1 =new HashMap<Integer,Integer>();
        Map<Integer,Integer>map2 =new HashMap<Integer,Integer>();

        map1.put(1,10);
        map1.put(2,20);
        map1.put(3,30);
        map1.put(2,10);
        map1.put(5,20);

        map1.putAll(map2);
        System.out.println(map2);

      //  System.out.println(map1.isEmpty());

       // System.out.println(map1.hashCode());
//        map1.put(4,40);
//        map1.put(5,50);
//        map1.put(6,60);

       // System.out.println(map1.getOrDefault(4,20));

        //System.out.println(map1.get(20));

       // System.out.println(map1.equals(map2));

       // System.out.println(map.entrySet());
//        System.out.println(map.containsValue(10));
//
//        System.out.println(map);
    }
}
