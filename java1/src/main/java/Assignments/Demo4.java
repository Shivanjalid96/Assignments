package Assignments;

import java.util.*;

public class Demo4 {
    public static void main(String[] args) {

        Map weak = new WeakHashMap();

        String s1 = new String("B");
        String s2 = new String("c");

        weak.put(s1,1);
        weak.put(s2,2);

        System.out.println(weak);
        s2=null;
        s1=null;
        System.gc();

        System.out.println(weak.get(2));

    }
}
