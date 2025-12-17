package Collection;

import java.util.*;

public class MapMethods {
    public static void main(String[] args) {

        Map m = new HashMap();

        //put(K,V)
        m.put("A","Google");  //key not duplicates it is unique but values are duplicates
        m.put("B","Amazon");
        m.put("C","Apple");
        m.put("D","Microsoft");
        m.put("E","Microsoft");

        m.put(10,"Kanha");
        m.put(10,"Ashish");
        m.put(4,"Rahul");

        System.out.println(m);

        //remove(java.lang.Object);
        m.remove("C");
        System.out.println(m);

        //get(java.lang.Object);  //value of key returns get
        System.out.println(m.get("B"));   //Amazon

        //containsKey(java.lang.Object);
        System.out.println(m.containsKey("C"));  //false

        //containsValue(java.lang.Object);
        System.out.println(m.containsValue("Google"));   //true

        //equals(java.lang.Object);
        System.out.println(m.equals("E"));  //false
        System.out.println("B".equals("D"));  //false

        //putIfAbsent(K,V);
      // System.out.println(m.putIfAbsent(""));

        //replace(K,V);

        //int size();

        //isEmpty();

        //Clear();

        System.out.println(m);
    }
}
