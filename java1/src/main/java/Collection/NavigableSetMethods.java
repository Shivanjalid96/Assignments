package Collection;

import java.util.*;

public class NavigableSetMethods {
    public static void main(String[] args) {

        NavigableSet ns = new TreeSet() ;

        ns.add(20);
        ns.add(70);
        ns.add(40);
        ns.add(60);
        ns.add(10);
        ns.add(50);
        ns.add(30);

        System.out.println(ns); // [10, 20, 30, 40, 50, 60, 70]

        //lower(E)         //less than
        System.out.println(ns.lower(40));  //30
        System.out.println(ns.lower(45)); // 40

        //floor(E)  //less than=
        System.out.println(ns.floor(40)); //40
        System.out.println(ns.floor(45)); //40

        //ceiling(E)  // greater than=
        System.out.println(ns.ceiling(40));  //40

        //higher(E)   // greater than
       System.out.println(ns.higher(40));   //50

        //pollFirst()  //
        System.out.println(ns.pollFirst());  //10

        //pollLast()   //
        System.out.println(ns.pollLast()); //70

        System.out.println(ns);

    }
}

// [10, 20, 30, 40, 50, 60, 70]
//30
//40
//40
//40
//40
//50
//10
//70
//[20, 30, 40, 50, 60]
