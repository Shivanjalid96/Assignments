package Collection;

import java.util.*;

public class HashSetDemo2 {
    public static void main(String[] args) {

        LinkedHashSet hs = new LinkedHashSet();  // by sequence data print

        hs.add(10);
        hs.add(20);
        hs.add(30);
        hs.add(40);
        hs.add(16);
        hs.add(50);

        System.out.println(hs);
    }
}

//[10, 20, 30, 40, 16, 50]

/*
public class HashSetDemo2 {
    public static void main(String[] args) {

        HashSet hs = new HashSet();   random data print

        hs.add(10);
        hs.add(20);
        hs.add(30);
        hs.add(40);
        hs.add(16);
        hs.add(50);

        System.out.println(hs);
    }
}

 */