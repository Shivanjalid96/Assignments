package Collection;

import java.util.*;

public class TreeMapMethods {
    public static void main(String[] args) {

        TreeMap tm = new TreeMap();

        tm.put(18,"Virat");
        tm.put(7,"MSD");
        tm.put(45,"Rohit");
        tm.put(1,"KLRahul");
        tm.put(16,"Pandya");

        System.out.println(tm);

        //firstKey();
        System.out.println(tm.firstKey());  //1

        //lastKey();
        System.out.println(tm.lastKey());  //32

        //getCeilingEntry(K);
//        System.out.println(tm.getCeilingEntry(19));
//
//        //getFloorEntry(K);
//        System.out.println(tm.getFloorEntry(6));
//
//        //getHigherEntry(K);
//        System.out.println(tm.getHigherEntry(45));
    }
}
