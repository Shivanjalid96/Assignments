package Collection;

import java.util.*;

public class SetMethods {

    public static void main(String[] args) {

        Set s = new LinkedHashSet();

        //add(E);
        s.add(10);
        s.add(20);
        s.add(30);
        s.add(40);
        s.add(50);

        System.out.println(s);  //[10, 20, 30, 40, 16, 50]

         //remove(E);
        s.remove(30);
        s.remove(25);
        System.out.println(s);  // [10, 20, 40, 50]

        //size();
        System.out.println(s.size());

        //isEmpty();
        System.out.println(s.isEmpty());

        //contains(E)s
        System.out.println(s.contains(20));

        //clear();
       // System.out.println(s.clear());

    }
}
