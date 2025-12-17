package Collection;

import java.util.*;

public class HashSetDemo4 {
    public static void main(String[] args) {

        ArrayList al = new ArrayList();

        al.add(10);
        al.add(10);
        al.add(10);
        al.add(10);

        System.out.println(al);

        HashSet hs = new HashSet();

        System.out.println(hs);

        al.addAll(hs);

        ArrayList al1 = new ArrayList(hs);
        al = new ArrayList(hs);


    }
}
