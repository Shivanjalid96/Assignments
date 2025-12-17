package Assignments;

import java.util.*;

public class HashDemoKeys {
    public static void main(String[] args) {

//        Properties ptr = System.getProperties();
//        System.out.println(ptr);

        //Hashtable<Integer> tab =new Hashtable();
       // Map<String,String> user =new Properties(5,0.75f);

        HashSet<Integer> hs =new HashSet<>(5);

        hs.add(100);
        hs.add(99);
        hs.add(98);
        hs.add(97);
        hs.add(96);

        HashSet<Integer>set =new HashSet<>(hs.size());

            set = (HashSet)hs.clone();
            hs.clear();

         Iterator itr = hs.iterator();

           while (itr.hasNext()) {

         System.out.println(itr.next());
     }

        //hs.clear();
//        System.out.println(hs.isEmpty());
//
//        System.out.println(hs);
    }
}
