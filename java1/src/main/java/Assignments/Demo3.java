package Assignments;

import java.util.*;

public class Demo3 {

//    public static void main(String[] args) {
//
//        HashMap<Integer, String> map = new HashMap<Integer, String>(1,1);
//
//        map.put(1, "Apple");
//        map.put(0, "Microsoft");
//        map.put(2, "Google");
//
//
//        System.out.println(map.entrySet());
//
       // Object map1 = map.clone();

//        Map map1 = (Map)map.clone();
//        System.out.println(map1);
//    }




//    public static void main(String[] args) {
//
//        HashMap map = new HashMap();
//
//        map.put(1,"Apple");
//        map.put(2,"Microsoft");
//        map.put(3,"Google");
//
//        Object map1 = map.clone();
//
//        System.out.println(map);
//    }


    public static void main(String[] args) {

        //Map<Integer,Integer> map = new HashMap<Integer,Integer>();

//        map.put(1,10);
//        map.put(2,20);
//        map.put(3,30);
//        map.put(2,10);
//        map.put(4,20);



//        Map map = new HashMap();
//
//        map.put(20);
//        System.out.println(map);
//



//        for(Map.Entry<Integer,Integer>entry : map.entrySet());
//        System.out.println(entry.getKey()+":"+entry.getValues());







       HashMap<Integer,String> map = new HashMap<Integer,String >(1,1);

        map.put(1,"Meta");
        map.put(0,"Microsoft");
        map.put(3,"Meta");
        map.put(1,"Google");

        System.out.println(map.remove(1,"Google"));
        System.out.println(map);

       // System.out.println(map.putIfAbsent(0,"Apple"));

        //System.out.println(map.containsKey(1));

       // System.out.println(map.get(3));
    }
}
